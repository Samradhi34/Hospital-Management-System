package com.hms.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hms.dto.DoctorDTO;
import com.hms.entity.Doctor;
import com.hms.mapper.DoctorMapper;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Root;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DoctorCriteriaService {

	@PersistenceContext
	private final EntityManager entityManager;

	private final DoctorMapper doctorMapper;

	public List<DoctorDTO> findDoctorsBySpecialization(String specialization) {

		CriteriaBuilder cb = entityManager.getCriteriaBuilder();

		CriteriaQuery<Doctor> cq = cb.createQuery(Doctor.class);

		Root<Doctor> root = cq.from(Doctor.class);

		if (specialization != null && !specialization.isBlank()) {
			cq.where(cb.equal(root.get("specialization"), specialization));
		}

		List<Doctor> doctors = entityManager.createQuery(cq).getResultList();
		return doctors.stream().map(doctorMapper::entityToDTO).toList();

	}

	/**
	 * Search doctor by name Like & fetch by department
	 * 
	 * @param name
	 * @return
	 */
	public List<DoctorDTO> SearchDoctorsByName(String name) {

		/**
		 * Obtain a CriteriaBuilder instance from the EntityManager
		 */
		CriteriaBuilder cb = entityManager.getCriteriaBuilder();

		/**
		 * Create a CriteriaQuery instance - which tells want to build Query which
		 * returns a Doctor object
		 */
		CriteriaQuery<Doctor> cq = cb.createQuery(Doctor.class);

		/**
		 * Define the root entity from which the query will start.-> from here we starts
		 * the query from Doctor table entity
		 */
		Root<Doctor> root = cq.from(Doctor.class);

		/**
		 *  here, we are eagerly fetching the department
		 */
		root.fetch("departments", JoinType.LEFT);

		cq.select(root).where(cb.like(root.get("name"), "%" + name + "%"));

		List<Doctor> doctors = entityManager.createQuery(cq).getResultList();

		return doctors.stream().map(doctorMapper::entityToDTO).toList();
	}

	/**
	 * CriteriaBuilder: This is the starting point for constructing queries using
	 * the Criteria API. The CriteriaBuilder interface provides methods to create
	 * various types of criteria, such as CriteriaQuery, Predicate, Expression, etc.
	 * 
	 * CriteriaQuery<T>: Represents a specific query structure. It is a generic
	 * interface where T represents the result type of the query. It supports
	 * various methods to define the query's select, where, order by, group by, and
	 * having clauses.
	 * 
	 * Root<T>: Represents the entity that is being queried. It acts as the root
	 * from which all paths in the query are derived.
	 * 
	 * Predicate: Used to form conditional expressions in the query. Predicates can
	 * be combined using logical operators such as AND, OR, and NOT.
	 * 
	 * Expression<T>: Represents an expression over the data in the query. It can be
	 * used to refer to entity attributes, perform arithmetic operations, or apply
	 * functions.
	 */

}
