package com.hms.controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hms.entity.Insurance;
import com.hms.repository.InsuranceRepository;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@Tag(name = "Insurance-Controller-API's", description = "Insurance related API's")
@RestController
@RequestMapping("/insurance")
@RequiredArgsConstructor
public class InsuranceController {
	
	private final InsuranceRepository insuranceRepository;
	
	@PostMapping
	public Insurance createInsurance(@RequestBody Insurance insurance) {
		return insuranceRepository.save(insurance);
	}

}
