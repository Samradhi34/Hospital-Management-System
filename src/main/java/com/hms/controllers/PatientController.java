package com.hms.controllers;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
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

import com.hms.constant.BloodGroupType;
import com.hms.dto.BloodGroupCountResponseEntity;
import com.hms.dto.PatientDTO;
import com.hms.entity.Insurance;
import com.hms.service.PatientService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Tag(name = "Patient-Controller-API's", description = "Patient related API's")
@RestController
@RequiredArgsConstructor
@RequestMapping("/patient")
public class PatientController {

	private final PatientService patientService;

	@GetMapping("/viewAll")
	@Operation(summary = "Get all patients")
	public ResponseEntity<List<PatientDTO>> getAllPatients() {
		return ResponseEntity.ok(patientService.getAllPatients());
	}

	@GetMapping("/paged")
	@Operation(summary = "Get all patients Using pagination ")
	public Page<PatientDTO> getAllPatientsPaged(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "5") int size, @RequestParam(defaultValue = "id") String sortBy) {
		return patientService.getAllPatients(PageRequest.of(page, size, Sort.by(sortBy)));
	}

	@GetMapping("/{id}")
	@Operation(summary = "Get patient by ID")
	public ResponseEntity<PatientDTO> getPatientById(@PathVariable Long id) {
		return ResponseEntity.ok(patientService.getPatientById(id));
	}

	@Operation(summary = "Get patient by name")
	@GetMapping("/{byname}")
	public ResponseEntity<PatientDTO> getPatientByName(@PathVariable("byname") String byname) {
		return ResponseEntity.ok(patientService.getPatientByName(byname));
	}

	/**
	 * http://localhost:8081/api/patients/birthOrEmail?birthDate=2000-03-07&email=Mahi@gmail.com
	 * 
	 * @param birthDate
	 * @param email
	 * @return
	 */
	@Operation(summary = "Get patients by birth date or email")
	@GetMapping("/birthOrEmail")
	public ResponseEntity<List<PatientDTO>> getPatientByBirthDateOrEmail(
			@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate birthDate,
			@RequestParam String email) {
		List<PatientDTO> patientByBirthDateOrEmail = patientService.getPatientsByBirthDateOrEmail(birthDate, email);
		return ResponseEntity.ok(patientByBirthDateOrEmail);
	}

	/**
	 * Search by partial name -Containing OrderBy Id Desc -
	 * http://localhost:8081/api/patients/search?query=arnav
	 * 
	 * @param query
	 * @return
	 */
	@Operation(summary = "Search by partial name")
	@GetMapping("/search")
	public ResponseEntity<List<PatientDTO>> searchPatients(@RequestParam String query) {
		List<PatientDTO> searchByName = patientService.searchByName(query);
		return ResponseEntity.ok(searchByName);

	}

	/**
	 * - http://localhost:8081/api/patients/bornAfter?date=2000-01-01
	 * 
	 * @param date
	 * @return
	 */
	@Operation(summary = "Get patients born after a date")
	@GetMapping("/bornAfter")
	public ResponseEntity<List<PatientDTO>> getPatientsBornAfter(
			@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
		List<PatientDTO> patientsBornAfter = patientService.getPatientsBornAfter(date);
		return ResponseEntity.ok(patientsBornAfter);
	}

	/**
	 * - http://localhost:8081/api/patients/bloodGroup/O_POSITIVE
	 * 
	 * @param bloodGroup
	 * @return
	 */
	@Operation(summary = "Get patients by blood group")
	@GetMapping("/bloodGroup/{bloodGroup}")
	public ResponseEntity<List<PatientDTO>> getPatientsByBloodGroup(@PathVariable BloodGroupType bloodGroup) {
		List<PatientDTO> byBloodGroup = patientService.getPatientsByBloodGroup(bloodGroup);
		return ResponseEntity.ok(byBloodGroup);
	}

	@GetMapping("/nameStartingWith/{nameStartingWith}")
	public ResponseEntity<List<PatientDTO>> getPatientDetailsByNameStartingWith(
			@PathVariable("nameStartingWith") String name) {
		return ResponseEntity.ok(patientService.getPatientDetailsByNameStartingWith(name));
	}

	/**
	 * Count each blood group
	 * 
	 * @return
	 */
	@GetMapping("/bloodGroupCount")
	public ResponseEntity<List<BloodGroupCountResponseEntity>> getBloodGroupCounts() {
		List<BloodGroupCountResponseEntity> bloodGroupCounts = patientService.getBloodGroupCounts();
		return ResponseEntity.ok(bloodGroupCounts);
	}

	/**
	 * Update patient name
	 * 
	 * @param id
	 * @param newName
	 * @return
	 */
	@PutMapping("/updateName/{id}")
	public ResponseEntity<String> updatePatientName(@PathVariable("id") Long id, @RequestParam("name") String newName) {
		int updated = patientService.updatePatientName(id, newName);
		return ResponseEntity.ok(updated > 0 ? "Updated Successfully" : "No record found");
	}

	/**
	 * Create patient
	 * 
	 * @param patientDTO
	 * @return
	 */
	@PostMapping("/adding")
	public ResponseEntity<PatientDTO> createPatient(@Valid @RequestBody PatientDTO patientDTO) {
		return ResponseEntity.status(HttpStatus.CREATED).body(patientService.savePatient(patientDTO));
	}

	@DeleteMapping("/id/{id}")
	public ResponseEntity<Void> deletePatient(@PathVariable Long id) {
		patientService.deletePatient(id);
		return ResponseEntity.noContent().build();
	}

	@PutMapping("/{id}/insurance")
	public ResponseEntity<PatientDTO> assignInsuranceToPatient(@PathVariable("id") Long id,
			@RequestBody Insurance insurance) {

		PatientDTO UpdatedEntity = patientService.assignInsuranceToPatient(id, insurance);

		return ResponseEntity.ok(UpdatedEntity);

	}

}
