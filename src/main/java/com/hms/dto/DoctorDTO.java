package com.hms.dto;

import com.hms.validations.ValidEmail;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class DoctorDTO {
	
	private Long id;
	
	@NotBlank(message = "Doctor name is required")
	@Size(max = 100, message = "Name cannot exceed 100 characters")
	private String name;
	
	@NotBlank(message = "Specialization is required")
    @Size(max = 100, message = "Specialization cannot exceed 100 characters")
	private String specialization;
	
//	@Email(message = "Invalid email format")
	@NotBlank(message = "Email is required")
	@ValidEmail
	private String email;
	
	private Integer experience;

}
