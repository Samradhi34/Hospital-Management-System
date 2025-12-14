package com.hms.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hms.dto.DoctorDTO;
import com.hms.service.DoctorCriteriaService;
import com.hms.service.DoctorService;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Tag(name = "Doctor-Controller-API's", description = "Doctor related API's")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/doctors")
public class DoctorController {
	
	private final DoctorService doctorService;
	private final DoctorCriteriaService doctorCriteriaService;
	
	
	//Get All doctors
	@GetMapping
	public ResponseEntity<List<DoctorDTO>> getAllDoctors(){
		return ResponseEntity.ok(doctorService.getAllDoctors());
	}
	
	//Get doctor by ID
	@GetMapping("id/{id}")
	public ResponseEntity<DoctorDTO> getDoctorByID(@PathVariable("id") Long id){
		return ResponseEntity.ok(doctorService.getDoctorById(id));
	}
	
	//Create Doctor
	@PostMapping
	public ResponseEntity<DoctorDTO> createDoctor(@Valid @RequestBody DoctorDTO doctorDTO){
		return ResponseEntity.ok(doctorService.createDoctor(doctorDTO));
	}
	
	//Update doctor
	@PutMapping("edit/{id}")
	public ResponseEntity<DoctorDTO> updateDoctor(@PathVariable("id") Long id, @RequestBody DoctorDTO doctorDTO){
		return ResponseEntity.ok(doctorService.updateDoctor(id, doctorDTO));
	}
	
	//Delete Doctor 
	@DeleteMapping("delete/{id}")
	public ResponseEntity<String> deleteDoctor(@PathVariable("id") Long id){
		doctorService.deleteDoctor(id);
		return ResponseEntity.ok("Doctor deleted Successfully with id : "+id);
	}
	
	@GetMapping("specialization/{specialization}")
	public ResponseEntity<List<DoctorDTO>> getDoctorsBySpecialization(@PathVariable("specialization") String specialization){
		return ResponseEntity.ok(doctorCriteriaService.findDoctorsBySpecialization(specialization));
	}
	
	@GetMapping("byname/{name}")
	public ResponseEntity<List<DoctorDTO>> getDoctorsByName(@PathVariable("name") String name){
		return ResponseEntity.ok(doctorCriteriaService.SearchDoctorsByName(name));
	}
	
	
	@GetMapping("/search")
	public ResponseEntity<List<DoctorDTO>> searchDoctors(
			@RequestParam(required = false)  String name,
			@RequestParam(required = false)  String specialization,
			@RequestParam(required = false)  String email,
			@RequestParam(required = false)  Integer experience
	){
		List<DoctorDTO> searchDoctors = doctorService.searchDoctors(name, specialization, email, experience);
		
		return ResponseEntity.ok(searchDoctors);
	}

}
