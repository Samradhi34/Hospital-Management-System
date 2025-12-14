
package com.hms.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.hms.constant.BloodGroupType;
import com.hms.dto.BloodGroupCountResponseEntity;
import com.hms.entity.Insurance;
import com.hms.entity.PatientEntity;

import jakarta.transaction.Transactional;

//@Component
//@Service
//@Repository // it will work without it also 
public interface PatientRepository extends JpaRepository<PatientEntity, Long> {

	/**
	 * 
	 * EntityGraph is a declarative way to specify which associations should be
	 * eagerly loaded
	 * 
	 * ENTITY graph Types:
	 * 
	 * LOAD → Load the attributes defined in the graph eagerly, but other
	 * associations follow their default fetch type.
	 * 
	 * FETCH → Force the graph attributes to be fetched eagerly even if they were
	 * marked LAZY.
	 */ 

	// Load patient with appointments + insurance
	@EntityGraph(value = "Patient.withAppointmentsAndInsurance", type = EntityGraph.EntityGraphType.LOAD)
	Optional<PatientEntity> findById(Long id);

	@EntityGraph(attributePaths = { "appointments", "insurance" })
	List<PatientEntity> findAll();

	PatientEntity findByName(String name);

	List<PatientEntity> findByBirthDateOrEmail(LocalDate birthDate, String email);

	PatientEntity findByBirthDateBetween(LocalDate startDate, LocalDate endDate);

	List<PatientEntity> findByNameContainingIgnoreCaseOrderByIdDesc(String query);

	List<PatientEntity> findPatientDetailsByNameStartingWith(String name, Sort sort);

	/**
	 * The @Modifying annotation in Spring Data JPA is used to indicate that a
	 * custom query defined with @Query annotation will modify the database.
	 * 
	 * When performing operations that alter data, such as INSERT, UPDATE, or
	 * DELETE, @Modifying is required.
	 * 
	 */

	@Modifying
	@Transactional
	@Query("UPDATE Patient p SET p.insurance = :insurance WHERE p.id = :id")
	int assignInsuranceToPatient(@Param("id") Long id, @Param("insurance") Insurance insurance);

	/**
	 *  Query Annotation for custom JPQL
	 * @param birthDate
	 * @return
	 */
	@Query("SELECT p FROM Patient p WHERE p.birthDate > :birthDate")
	List<PatientEntity> findByBornAfterDate(@Param("birthDate") LocalDate birthDate);

	@Query("SELECT p FROM Patient p WHERE p.bloodGroup= :bloodGroup")
	List<PatientEntity> findByBloodGroup(@Param("bloodGroup") BloodGroupType bloodGroup);

	/**
	 * Projection means choosing which columns (or expressions) the query shall
	 * return.
	 * 
	 * Selection means which rows are to be returned.
	 */

	// ( Class /DTO )Projection Query cannot work with native Queries
	@Query("SELECT new com.hms.hospital_management_springJPA.dto.BloodGroupCountResponseEntity(p.bloodGroup, COUNT(p)) FROM Patient p GROUP BY p.bloodGroup")
	List<BloodGroupCountResponseEntity> countEachBloodGroupType();
//	List<Object[]> countEachBloodGroupType();

	// Using Native Query in jPAR Repository
	@Query(value = "SELECT * FROM Patient", nativeQuery = true)
	Page<PatientEntity> findAllPatients(Pageable pageable);

	@Transactional
	@Modifying
	@Query("UPDATE Patient p SET p.name = :name WHERE p.id = :id") 
	int updateNameWithId(@Param("name") String name, @Param("id") Long id);

	/**
	 * -> LEFT JOIN FETCH + EAGER fetch never mix karo, this is creates the reason
	 * of duplicate queries & N+1 problem.
	 * 
	 * -> LAZY fetch + EntityGraph = perfect combination.
	 * 
	 */

	/**
	 * 
	 * 2nd method of solution for N+1 problem JOIN FETCH is a JPQL keyword that
	 * tells Hibernate to fetch an association eagerly in the same query instead of
	 * using lazy loading.
	 * 
	 * Without it, @OneToMany or @ManyToOne marked as LAZY would trigger N+1 queries
	 * when you access the association
	 * 
	 */

	/**
	 *  Custom Query
	 * @return
	 */
//	@Query("SELECT p FROM Patient p LEFT JOIN FETCH p.appointments a LEFT JOIN FETCH a.doctor")
	@Query("SELECT p FROM Patient p LEFT JOIN FETCH p.appointments")
	List<PatientEntity> findAllPatientWithAppointment();

}
