package com.hms.entity;

import java.util.List;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.NamedAttributeNode;
import jakarta.persistence.NamedEntityGraph;
import jakarta.persistence.NamedSubgraph;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * on Doctor (to fetch departments + appointments)
 */
@NamedEntityGraph(
		name = "Doctor.withAppointmentsPatientsInsuranceAndDepartments",
		attributeNodes = {
				@NamedAttributeNode("departments"),
				@NamedAttributeNode(value = "appointments", subgraph = "appointmentsWithPatientInsurance")
		},
		subgraphs = {
				@NamedSubgraph(
						name="appointmentsWithPatientInsurance",
						type = Appointment.class,
						attributeNodes = {
								@NamedAttributeNode(value= "patient", subgraph="patientWithInsurance")
						}
				),
				@NamedSubgraph(
						name="patientWithInsurance",
						type = PatientEntity.class,
						attributeNodes = {
								@NamedAttributeNode(value= "insurance")
						}
				)
		}
)

@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
@Getter
@Setter
@Entity
public class Doctor {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false, length = 100 )   //nullable = false-> means it is required feild
	private String name;
	
	@Column(length = 100)
	private String specialization; 
	
	@Column(unique = true, nullable = false, length = 100)
	private String email;
	
	@Column
	private Integer experience;
	
	@ManyToMany(mappedBy = "doctors")
	private Set<Department> departments; 
	
	@OneToMany(mappedBy = "doctor")
	@JsonManagedReference("doctor-appointments")
	private List<Appointment> appointments;

}
