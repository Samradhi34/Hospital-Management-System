package com.hms.controllers;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hms.dto.DailyAppointmentReport;
import com.hms.entity.Appointment;
import com.hms.service.AppointmentCriteriaService;
import com.hms.service.AppointmentService;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@Tag(name = "Appointment-Controller-API's", description = "Appointment related API's")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class AppointmentController {
	
	private final AppointmentService appointmentService;
	private final AppointmentCriteriaService appointmentCriteriaService;
	

//    @InitBinder
//    public void initBinder(WebDataBinder binder) {
//    	
//        binder.registerCustomEditor(LocalDateTime.class, new PropertyEditorSupport() {
//        	
//            @Override
//            public void setAsText(String text) {
//                if (text != null) {
//                    text = text.trim(); // remove spaces/newlines
//                    setValue(LocalDateTime.parse(text, DateTimeFormatter.ISO_DATE_TIME));
//                }
//            }
//        });
//    }
	
	@GetMapping("/reports/daily-schedule")
	public List<DailyAppointmentReport> fetchDailySchedule(){
		return appointmentService.getTodaySchedule();
	}
	
	@GetMapping("/appointments/doctor-date")
	public List<Appointment> findAppointmentByDoctorAndDateRange(
			@RequestParam("doctorId") Long doctorId,
			@RequestParam("start") @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime start,
			@RequestParam("end") @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime end){
		
		return appointmentCriteriaService.findAppointmentByDoctorAndDateRange(doctorId, start, end);
	}
	
	//@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)

}
