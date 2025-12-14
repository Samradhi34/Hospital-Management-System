package com.hms.hospital_management_springJPA.testcontroller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hms.controllers.DoctorController;
import com.hms.dto.DoctorDTO;
import com.hms.service.DoctorCriteriaService;
import com.hms.service.DoctorService;

@WebMvcTest(DoctorController.class)
public class DoctorTestController {

	@Autowired
	private MockMvc mockMvc;

	@MockBean
	private DoctorService doctorService;

	@MockBean
	private DoctorCriteriaService criteriaService;
	
	@MockBean
	private ObjectMapper mapper;

	@Test
	void testGetAllDoctors() throws Exception {
		// Mock return value from service
		DoctorDTO doctor = new DoctorDTO(1L, "Dr. John", "Ortho", "john@hospital.com",10);

		Mockito.when(doctorService.getAllDoctors()).thenReturn(List.of(doctor));

		// Call GET /api/doctors and check response
		mockMvc.perform(
				 get("/api/doctors"))
		        .andExpect(status().isOk()) // HTTP 200
				.andExpect(jsonPath("$[0].name").value("Dr. John"));
	}

}
