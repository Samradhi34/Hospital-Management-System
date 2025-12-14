package com.hms.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hms.dto.DailyAppointmentReport;
import com.hms.entity.Appointment;
import com.hms.entity.Doctor;
import com.hms.entity.PatientEntity;
import com.hms.model.AppointmentId;
import com.hms.repository.AppointmentRepository;
import com.hms.repository.DoctorRepository;
import com.hms.repository.PatientRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AppointmentService {
	
	private final AppointmentRepository appointmentRepository;
	private final DoctorRepository doctorRepository;
	private final PatientRepository patientRepository;
	
	private final AsyncNotificationService asyncNotificationService; 
	
	@Transactional
	public Appointment createNewAppointment(Appointment appointment, Long doctorId, Long patientId) {
		
		Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
		PatientEntity patient = patientRepository.findById(patientId).orElseThrow();
		
		if(appointment.getId() != null) throw new IllegalArgumentException("Appointment should not having ID");
		
		 // Build composite key (patientId + doctorId + appointmentTime)
	    AppointmentId id = new AppointmentId();
	    id.setDoctorId(doctorId);
	    id.setPatientId(patientId);
		
		//Update appointment
	    appointment.setId(id);
		appointment.setPatient(patient);
		appointment.setDoctor(doctor);
		
		//To maintain Bidirectional consistency
		patient.getAppointments().add(appointment);
		
		//Save appointment
		Appointment saved = appointmentRepository.save(appointment);
		
		asyncNotificationService.sendAppointmentEmail(
				saved.getPatient().getEmail(),
				"Your appointment is confirmed for "+ saved.getAppointmentTime()
		);
		
		return saved;
		
	}
	
	@Transactional
	public Appointment reAssignAppointmentToAnotherDoctor(AppointmentId appointmentId, Long doctorId) {
		
		Appointment appointment = appointmentRepository.findById(appointmentId).orElseThrow();
		Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
		
		//this will automatically call the update, because it is dirty
		appointment.setDoctor(doctor);
		
		doctor.getAppointments().add(appointment); //just for bidirectional consistency
	
		
		return appointment;
		
	}
	
	public List<DailyAppointmentReport> getTodaySchedule(){
		return appointmentRepository.fetchTodayAppointments();
	}

}
