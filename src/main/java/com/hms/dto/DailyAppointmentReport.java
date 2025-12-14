package com.hms.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DailyAppointmentReport {
	
	//This helps admins print a daily schedule sheet or build a dashboard view
	
	private LocalDateTime appointmentTime;
	private String doctorName;
	private String specialization;
	private String patientName;
	private String patientEmail;
	private String reason;
	
}
