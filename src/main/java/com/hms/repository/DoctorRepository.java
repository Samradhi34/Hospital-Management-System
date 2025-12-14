package com.hms.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.hms.entity.Doctor;

/**
 * JpaSpecificationExecutor : gives Specification (dynamic filters)
 */

public interface DoctorRepository extends JpaRepository<Doctor, Long>,JpaSpecificationExecutor<Doctor>{
	
	 /**
	  *  This will fetch doctor + appointments + departments in a single query
	  */
	@EntityGraph(value = "Doctor.withAppointmentsPatientsInsuranceAndDepartments", type = EntityGraph.EntityGraphType.LOAD)
	Optional<Doctor> findById(Long id);
	
	
	@EntityGraph(value = "Doctor.withAppointmentsPatientsInsuranceAndDepartments", type = EntityGraph.EntityGraphType.LOAD)
	List<Doctor> findAll();

	
}
