package com.hms.entity;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.hms.model.AppointmentId;

import jakarta.persistence.Column;
import jakarta.persistence.ColumnResult;
import jakarta.persistence.ConstructorResult;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * @SqlResultSetMapping : It used to map the result of a native SQL query to
 *                      DTOs or entities (Java object)
 */
@SqlResultSetMapping(name = "DailyAppointmentMapping", classes = @ConstructorResult(targetClass = com.hms.dto.DailyAppointmentReport.class, columns = {
		@ColumnResult(name = "appointment_time", type = java.time.LocalDateTime.class),
		@ColumnResult(name = "doctor_name", type = String.class),
		@ColumnResult(name = "specialization", type = String.class),
		@ColumnResult(name = "patient_name", type = String.class),
		@ColumnResult(name = "patient_email", type = String.class),
		@ColumnResult(name = "reason", type = String.class) })

)

/**
 * @NamedNativeQuery: Stores a native SQL query with a name on an entity.
 */
@NamedNativeQuery(name = "Appointment.getDailySchedule", query = """
		     SELECT a.appointment_time,
		            d.name as doctor_name,
		            d.specialization,
		            p.name as patient_name,
		            p.email as patient_email,
		            a.reason
		     FROM appointment a
		     JOIN doctor d ON a.doctor_id = d.id
		     JOIN patient p ON a.patient_id = p.id
		     WHERE DATE(a.appointment_time) = CURRENT_DATE
		     ORDER BY a.appointment_time ASC
		""", resultSetMapping = "DailyAppointmentMapping")

@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
@Getter
@Setter
@Entity
public class Appointment {

//	@Id
//	@GeneratedValue(strategy = GenerationType.IDENTITY)
//	private Long id;

	@EmbeddedId
	private AppointmentId id;   //composite key

	@Column(nullable = false)
	private LocalDateTime appointmentTime;

	@Column(length = 500)
	private String reason;

	/**
	 * @MapsId : It tells JPA This foreign key also acts as part of my primary key (Links foreign key to primary key field automatically).
	 */

	// Many appointment to one patient
	@ManyToOne
	@ToString.Exclude
	@MapsId("patientId") // tells JPA: use patientId from AppointmentId
	@JoinColumn(name = "patient_id", nullable = false) // Here, Patient is reequired & not nullable
	@JsonBackReference("patient-appointments") // prevents infinite loop (Patient → Appointments → Patient)
	private PatientEntity patient;

	/**
	 * @JsonManagedReference → Marks the parent side of the relationship
	 *                       (Patient/Doctor).
	 * 
	 * @JsonBackReference → Marks the child side (Appointment).
	 */

	// Bidirectional mapping btw appointment to doctor
	@ManyToOne(fetch = FetchType.LAZY)
	@ToString.Exclude
	@MapsId("doctorId") // tells JPA: use doctorId from AppointmentId
	@JoinColumn(nullable = false)
	@JsonBackReference("doctor-appointments") // (Marks the child side)prevents infinite loop (Doctor → Appointments →Doctor)
	private Doctor doctor;

}
