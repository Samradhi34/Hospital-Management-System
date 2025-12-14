package com.hms.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.hms.entity.Appointment;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

@Service
public class AppointmentCriteriaService {
	
	@PersistenceContext
	private EntityManager entityManager;
	
	public List<Appointment> findAppointmentByDoctorAndDateRange(Long doctorId, LocalDateTime start, LocalDateTime end)
	{
		
		CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		CriteriaQuery<Appointment> cq = cb.createQuery(Appointment.class);
		Root<Appointment> root = cq.from(Appointment.class);
		
		
		Join<Object, Object> doctorJoin = root.join("doctor");
		
		Predicate doctorPredicate = cb.equal(doctorJoin.get("id"), doctorId);
		
		Predicate datePredicate = cb.between(root.get("appointmentTime"),start,end);
		
		cq.select(root).where(cb.and(doctorPredicate,datePredicate));
		
		return entityManager.createQuery(cq).getResultList();
		
	}

}
