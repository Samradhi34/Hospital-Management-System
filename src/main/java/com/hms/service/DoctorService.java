package com.hms.service;

import java.util.List;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.hms.dto.DoctorDTO;
import com.hms.entity.Doctor;
import com.hms.mapper.DoctorMapper;
import com.hms.repository.DoctorRepository;
import com.hms.specification.DoctorSpecification;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DoctorService {
	
	private final DoctorRepository doctorRepository;
	private final DoctorMapper doctorMapper;
	
	/**
	 * Create new Doctor
	 * @param doctorDTO
	 * @return
	 */
	public DoctorDTO createDoctor(DoctorDTO doctorDTO) {
		Doctor doctor = doctorMapper.dtoToEntity(doctorDTO);
		Doctor saveDoctore = doctorRepository.save(doctor);
		return doctorMapper.entityToDTO(saveDoctore);
	}
	
	/**
	 * Get All Doctors
	 * @return
	 */
	public List<DoctorDTO> getAllDoctors(){
		return doctorRepository.findAll()
				.stream()
				.map(doctorMapper::entityToDTO)
				.toList();
	}
	
	/**
	 * Get Doctor by ID
	 * @param id
	 * @return
	 */
	public DoctorDTO getDoctorById(Long id) {
		Doctor doctor = doctorRepository.findById(id)
				.orElseThrow(()-> new RuntimeException("Doctor not found with id : "+id));
		return doctorMapper.entityToDTO(doctor);
	}
	
	/**
	 * Update Doctor
	 * @param id
	 * @param doctorDTO
	 * @return
	 */
	public DoctorDTO updateDoctor(Long id, DoctorDTO doctorDTO) {
		
		Doctor existingDoctor = doctorRepository.findById(id)
				.orElseThrow(()-> new RuntimeException("Doctor not found with id : "+id) );
		
		/**
		 *  Copy fields from DTO → existingDoctor
		 */
		existingDoctor.setName(doctorDTO.getName());
		existingDoctor.setSpecialization(doctorDTO.getSpecialization());
		existingDoctor.setEmail(doctorDTO.getEmail());
		
		Doctor updateDoctor = doctorRepository.save(existingDoctor);
		
		return doctorMapper.entityToDTO(updateDoctor);
		
	}
	
	/**
	 *  Delete Doctor
	 * @param id
	 */
	public void deleteDoctor(Long id) {
		if(!doctorRepository.existsById(id)) {
			throw new RuntimeException("Doctor not found with id : "+id);
		}
		doctorRepository.deleteById(id);
	}
	
	
	public List<DoctorDTO> searchDoctors(String name, String specialization, String email, Integer experience){
		
		/**
		 * Start with empty specification
		 */
		Specification<Doctor> specification = 
//				Specification.where(DoctorSpecification.hasNameLike(name))
				DoctorSpecification.hasNameLike(name)
				.and(DoctorSpecification.hasSpecification(specialization))
		        .and(DoctorSpecification.hasEmail(email))
		        .and(DoctorSpecification.hasExperience(experience));
		
		/**
		 * Fetch matching entities
		 */
		List<Doctor> doctors = doctorRepository.findAll(specification);
		
		/**
		 * Convert entities to DTO using DoctorMapper
		 */
		return doctors.stream()
				.map(doctorMapper::entityToDTO)
				.toList();
				
	}
	
	
	

}
