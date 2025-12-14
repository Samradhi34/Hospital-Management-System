package com.hms.service;

import org.springframework.stereotype.Service;

import com.hms.entity.Insurance;
import com.hms.entity.PatientEntity;
import com.hms.repository.PatientRepository;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class InsuranceService {
	
	private final PatientRepository patientRepository;
	
	@Transactional
	public PatientEntity assignInsuranceToPatient(Insurance insurance, Long patientId) {
		
		PatientEntity patient = patientRepository.findById(patientId)
				.orElseThrow(()-> new EntityNotFoundException("Patient not found with id : " +patientId));
		
		/**
		 * Patient is the owning side - >  step 1: assign insurance
		   
		   Patient has been dirty now (dirty checking)
		 */
		patient.setInsurance(insurance);   
		
		/**
		 * To maintaing consistent Bi-directional mapping
		 */
		insurance.setPatient(patient);
		
		return patientRepository.save(patient);   
		
	}
	
	@Transactional
	public PatientEntity disAssociateInsuranceFromPatient(Long patientId) {
		PatientEntity patient = patientRepository.findById(patientId)
				.orElseThrow(()-> new EntityNotFoundException("Patient not found with id : "+patientId));
		
		patient.setInsurance(null);
		return patient;
	}
	
	/**
	 * Create 3 appointments for a patient & then delete patient
	 */
	

}
