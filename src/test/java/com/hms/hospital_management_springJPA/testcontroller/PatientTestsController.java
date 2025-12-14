package com.hms.hospital_management_springJPA.testcontroller;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import com.hms.entity.PatientEntity;
import com.hms.repository.PatientRepository;
import com.hms.service.PatientService;

@SpringBootTest
public class PatientTestsController {
	
	@Autowired
	private PatientRepository patientRepository;
	
	@Autowired
	private PatientService patientService;
	
	
	@Test
	public void testPatientRepository() {
		List<PatientEntity> patientListOne = patientRepository.findAll();
		System.out.println(patientListOne);
		
		List<PatientEntity> patientListTwo = patientRepository.findAllPatientWithAppointment();
		System.out.println(patientListTwo);
		
//		PatientEntity p1 = new PatientEntity();
//		patientRepository.save(p1);
	}
	
	
	@Test
	public void testTransactionMethods() {
		
//		PatientEntity patientEntity = patientService.getPatientById(1L);
//		
//		PatientEntity patientEntity = patientRepository.findById(1L).orElseThrow(()->new EntityNotFoundException("Patient not found with id: 1"));
		
//		PatientEntity patientEntity = patientRepository.findByName("Mahi gupta");
		
//		List<PatientEntity> patientList = patientRepository.findByBirthDateOrEmail(LocalDate.of(1990, 1, 8), "Mahi@gmail.com");
		
//		List<PatientEntity> patientList = patientRepository.findByNameContainingOrderByIdDesc("an");
		
//		List<PatientEntity> patientList = patientRepository.findByBloodGroup(BloodGroupType.A_POSITIVE);
		
//		List<PatientEntity> patientList = patientRepository.findByBornAfterDate(LocalDate.of(2000, 3, 7));
		
//		List<PatientEntity> patientList = patientRepository.findAllPatients();
		
		Page<PatientEntity> patientList = patientRepository.findAllPatients(PageRequest.of(0, 2, Sort.by("name")));
		
		
		
		for(PatientEntity patient : patientList) {
			System.out.println(patient);
		}
		
		
		
//		List<Object[]> bloodGroupList = patientRepository.countEachyBloodGroupType();
//		for(Object[] object : bloodGroupList) {
//			System.out.println(object[0]+" "+object[1]);
//		}
		
//		int rowUpdated = patientRepository.updateNameWithId("vedanshh Bhatia",1L);
//		System.out.println(rowUpdated);
		
		
		//Using Projection
//		List<BloodGroupCountResponseEntity> bloodGroupList = patientRepository.countEachBloodGroupType();
//		for(BloodGroupCountResponseEntity bloodGroupCountResponse: bloodGroupList) {
//			System.out.println(bloodGroupCountResponse);
//		}
		
		
		
		
//		System.out.println(patientEntity);
		
	}

}
