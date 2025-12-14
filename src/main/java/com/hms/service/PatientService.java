package com.hms.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.hms.constant.BloodGroupType;
import com.hms.dto.BloodGroupCountResponseEntity;
import com.hms.dto.PatientDTO;
import com.hms.entity.Insurance;
import com.hms.entity.PatientEntity;
import com.hms.mapper.PatientMapper;
import com.hms.repository.PatientRepository;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PatientService {

	private final PatientRepository patientRepository;

	public List<PatientDTO> getAllPatients() {
		return patientRepository.findAll().stream() // Fetch all patients from DB (returns List<PatientEntity>)
				.map(PatientMapper::toDTO) // Convert each PatientEntity -> PatientDTO
				.toList(); // Collect back into a List<PatientDTO>
	}

	public Page<PatientDTO> getAllPatients(Pageable pageable) {
		return patientRepository.findAllPatients(pageable).map(PatientMapper::toDTO); // Entity → DTO
	}

	public PatientDTO getPatientById(Long id) {
		PatientEntity patientEntity = patientRepository.findById(id)
				.orElseThrow(() -> new EntityNotFoundException("Patient not found with id: " + id));
		return PatientMapper.toDTO(patientEntity);
	}

	public PatientDTO getPatientByName(String name) {
		return PatientMapper.toDTO(patientRepository.findByName(name));
	}

	public List<PatientDTO> getPatientsByBirthDateOrEmail(LocalDate birthDate, String email) {
		return patientRepository.findByBirthDateOrEmail(birthDate, email).stream().map(PatientMapper::toDTO) // Convert
																												// each
																												// PatientEntity
																												// ->
																												// PatientDTO
				.toList(); // Collect back into a List<PatientDTO>;
	}

	public List<PatientDTO> searchByName(String query) {
		return patientRepository.findByNameContainingIgnoreCaseOrderByIdDesc(query).stream().map(PatientMapper::toDTO) // Convert
																														// each
																														// PatientEntity
																														// ->
																														// PatientDTO
				.toList(); // Collect back into a List<PatientDTO>;
	}

	public List<PatientDTO> getPatientsBornAfter(LocalDate birthDate) {
		return patientRepository.findByBornAfterDate(birthDate).stream().map(PatientMapper::toDTO) // Convert each
																									// PatientEntity ->
																									// PatientDTO
				.toList(); // Collect back into a List<PatientDTO>;
	}

	// Sorting order for different fields
	public List<PatientDTO> getPatientDetailsByNameStartingWith(String name) {
		Sort sort = Sort.by(Sort.Order.asc("name"), Sort.Order.desc("birthDate"));
		return patientRepository.findPatientDetailsByNameStartingWith(name, sort).stream().map(PatientMapper::toDTO) // Convert
																														// each
																														// PatientEntity
																														// ->
																														// PatientDTO
				.toList(); // Collect back into a List<PatientDTO>;
	}

	public List<BloodGroupCountResponseEntity> getBloodGroupCounts() {
		return patientRepository.countEachBloodGroupType();
	}

	public List<PatientDTO> getPatientsByBloodGroup(BloodGroupType bloodGroup) {
		return patientRepository.findByBloodGroup(bloodGroup).stream().map(PatientMapper::toDTO) // Convert each
																									// PatientEntity ->
																									// PatientDTO
				.toList(); // Collect back into a List<PatientDTO>;
	}

	public void deletePatient(Long id) {
		if (!patientRepository.existsById(id)) {
			throw new IllegalArgumentException("Patient doesn't exists by ID : " + id);
		}
		patientRepository.deleteById(id);
	}

	public PatientDTO savePatient(PatientDTO patientDTO) {
		System.out.println("Inside save Service **************************");
		// Convert incoming DTO from Controller -> Entity
		PatientEntity patientEntity = PatientMapper.toEntity(patientDTO);

		// Save entity to DB (JPA takes care of insert/update)
		PatientEntity saved = patientRepository.save(patientEntity);

		// Convert saved entity back -> DTO (so API response is clean)
		return PatientMapper.toDTO(saved);
	}

	// if DB update fails (e.g. wrong ID), nothing will be saved.
	@Transactional
	public int updatePatientName(Long id, String newName) {
		return patientRepository.updateNameWithId(newName, id);
	}

	/**
	 * If the update query succeeds but fetching fails, the whole thing will
	 * rollback.
	 * 
	 * So DB never stays in incomplete state.
	 * 
	 */

	@Transactional
	public PatientDTO assignInsuranceToPatient(Long id, Insurance insurance) {

		// Update the patient
		patientRepository.assignInsuranceToPatient(id, insurance);

		// Fetch the updated patient
		PatientEntity updatedPatient = patientRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Patient not found with id " + id));

		// Convert to DTO
		return PatientMapper.toDTO(updatedPatient);
	}

//	updateNameWithId

//	@Transactional
//	public PatientEntity getPatientById(Long id) {
//		
//		 PatientEntity p1 = patientRepository.findById(id).orElseThrow();
//		 PatientEntity p2 = patientRepository.findById(id).orElseThrow();
//		 
//		 System.out.println(p1==p2);  //true 
//		 
//		 p1.setName("xxxxxx");
//		 
//		 return p1;
//		
//	}

}
