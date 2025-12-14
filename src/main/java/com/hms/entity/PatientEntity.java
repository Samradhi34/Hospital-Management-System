package com.hms.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.hms.constant.BloodGroupType;
import com.hms.model.Address;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.NamedAttributeNode;
import jakarta.persistence.NamedEntityGraph;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

//PatientEntity → fetch appointments + insurance in one go
@NamedEntityGraph(
		name = "Patient.withAppointmentsAndInsurance",
		attributeNodes = {
				@NamedAttributeNode("appointments"),
				@NamedAttributeNode("insurance")
		}
)

@Table(name = "Patient", // If you want to set table name & not want to use default snakeCase

		uniqueConstraints = {
//    		@UniqueConstraint(name="unique_patient_email", columnNames = {"email"}),
				@UniqueConstraint(name = "unique_patient_name_birthdate", columnNames = { "name", "birthDate" }), },

		indexes = { @Index(name = "idx_patient_birth_date", columnList = "birthDate") })

@Entity(name = "Patient")
@ToString
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PatientEntity { // patient_entity <- default snakeCase

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, length = 50) // nullable = false-> means it is required feild
	private String name;

//	@ToString.Exclude
	private LocalDate birthDate;

	@Column(unique = true, nullable = false)
	private String email;

	private String gender;

	@CreationTimestamp         // automatically set when record is created
	@Column(updatable = false)
	private LocalDateTime createdAt;

	@Enumerated(EnumType.STRING)
	private BloodGroupType bloodGroup;
	
	
	//instead of writing 4 columns everywhere, you just embed one object
	@Embedded
	private Address address;

	/**
	 * 
	 * In JPA, CascadeType defines which operations should be automatically
	 * propagated from a parent entity to its child entities in a relationship.
	 * 
	 * Here, we are using cascade- to save same changes in insurance as in patient
	 */

	// Owning side - It dictate foreign key
//	@OneToOne(cascade = { CascadeType.MERGE, CascadeType.PERSIST })
	@OneToOne(cascade = { CascadeType.ALL}, orphanRemoval = true)
	@JoinColumn(name = "patient_insurance_id")
	@JsonBackReference("patient-insurance")
	private Insurance insurance; // Join Column

	// One patient has many appointments
//	@OneToMany(mappedBy = "patient", fetch = FetchType.LAZY) // Inverse side - using ' mappedBy ' otherwise It create new Join table
//	@ToString.Exclude
//	@OneToMany(mappedBy = "patient", cascade = {CascadeType.REMOVE}, orphanRemoval = true, fetch = FetchType.EAGER) // Inverse side - using ' mappedBy ' otherwise It create new Join table
	@OneToMany(mappedBy = "patient", cascade = {CascadeType.REMOVE}, orphanRemoval = true, fetch = FetchType.LAZY) // Inverse side - using ' mappedBy ' otherwise It create new Join table
	@JsonManagedReference("patient-appointments")//Marks the parent side of the relationship
	private List<Appointment> appointments = new ArrayList<>();

}
