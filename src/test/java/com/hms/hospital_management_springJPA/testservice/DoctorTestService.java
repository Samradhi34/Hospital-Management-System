package com.hms.hospital_management_springJPA.testservice;

import static org.junit.Assert.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

import com.hms.dto.DoctorDTO;
import com.hms.entity.Doctor;
import com.hms.mapper.DoctorMapper;
import com.hms.repository.DoctorRepository;
import com.hms.service.DoctorService;

//@ExtendWith(MockitoExtension.class)
public class DoctorTestService {

	@InjectMocks
	private DoctorService doctorService;

	@Mock
	private DoctorRepository doctorRepository;

	@Mock
	private DoctorMapper doctorMapper;

	private Doctor doctor;
	private DoctorDTO doctorDTO;

	void setUp() {
		MockitoAnnotations.openMocks(this);

		doctor = Doctor.builder().id(1L).name("Dr.Paliwal").specialization("Cardiology").email("drpaliwal@gmail.com")
				.experience(10).build();

		doctorDTO = DoctorDTO.builder().id(1L).name("Dr.Paliwal").specialization("Cardiology")
				.email("drpaliwal@gmail.com").experience(10).build();
	}

	@Test
	void testCreateDoctor() {

		when(doctorMapper.dtoToEntity(doctorDTO)).thenReturn(doctor);
		when(doctorRepository.save(doctor)).thenReturn(doctor);
		when(doctorMapper.entityToDTO(doctor)).thenReturn(doctorDTO);

		DoctorDTO result = doctorService.createDoctor(doctorDTO);

		assertNotNull(result);
		assertEquals("Dr. Paliwal", result.getName());
		
		//times() -> It checks how many times a mocked method was called.

		verify(doctorRepository, times(1)).save(doctor);

	}

	@Test
	void testGetDoctorById() {
		//99L -> dummy non-existing ID to test the "not found" case.

		when(doctorRepository.findById(99L)).thenReturn(Optional.empty());

		RuntimeException exception = assertThrows(RuntimeException.class, () -> doctorService.getDoctorById(99L));

		assertEquals("Doctor not found with id : 99", exception.getMessage());

	}

	@Test
	void testDeleteDoctorFound() {

		when(doctorRepository.existsById(1L)).thenReturn(true);

		doctorService.deleteDoctor(1L);

		verify(doctorRepository, times(1)).deleteById(1L);

	}

	@Test
	void testDeleteDoctorNotFound() {

		when(doctorRepository.existsById(1L)).thenReturn(false);

		RuntimeException exception = assertThrows(RuntimeException.class, () -> doctorService.deleteDoctor(1L));

		assertEquals("Doctor not found with id : 1", exception.getMessage());
	}

}
