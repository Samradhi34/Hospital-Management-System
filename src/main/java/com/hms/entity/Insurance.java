package com.hms.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@Entity
public class Insurance {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false, unique = true, length = 50)
	private String policyNumber;
	
	@Column(nullable = false, length = 100)
	private String provider;
	
	@Column(nullable = false)
	private LocalDate validUntil;
	
	
	@CreationTimestamp           // automatically set when record is created
	@Column(nullable = false, updatable = false)
	private LocalDateTime createdAt;
	
//	@UpdateTimestamp
//    private LocalDateTime updatedAt;   // updates every time record is modified
	
	/**
	 * 
	 * Their must not be owning side in  both side, otherwise it create double source of truth not single source of truth
	 * (Which is not recommended practice)
	 * to Remove the problem of ambiguity in system relationship, their is a concept of owning & inverse side
	 * 
	 * To solve this problem : we are using 'mappedBy'
	 * 
	 * 
	 */
	
	/**
	 * Inverse side - It does not dictate foreign key
	 */
	@OneToOne(mappedBy = "insurance")
	@JsonManagedReference("patient-insurance")
	private PatientEntity patient;
	

}
