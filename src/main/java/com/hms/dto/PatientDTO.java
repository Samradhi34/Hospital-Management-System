package com.hms.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.hms.constant.BloodGroupType;
import com.hms.validations.ValidBirthDate;
import com.hms.validations.ValidEmail;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PatientDTO {
	
	private Long id;
	
	//validation annotations.
	
	@NotEmpty(message = "Patient name is required")
	@Schema(description = "The patient's name")
    private String name;
	
	@ValidBirthDate
	@Past(message = "Birth date must be in the past")
    private LocalDate birthDate;
	
//	@Email(message = "Invalid email format")
	@NotBlank(message = "Email is required")
	@ValidEmail
    private String email;
	
	@Pattern(regexp = "Male|Female|Other", message = "Gender must be Male, Female or Other")
    private String gender;
	
    private LocalDateTime createdAt;
    
    private BloodGroupType bloodGroup;

}
