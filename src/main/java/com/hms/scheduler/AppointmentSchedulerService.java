package com.hms.scheduler;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.hms.dto.DailyAppointmentReport;
import com.hms.repository.AppointmentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AppointmentSchedulerService {

	private final AppointmentRepository appointmentRepository;

	/**
	 * Fixed Rate (@Scheduled(fixedRate = …)) 
	 * Runs a task at a fixed interval irrespective of completion time.
	 * Example → If rate = 10 sec → it will trigger
	 * every 10 sec, even if previous execution is still running (so careful with
	 * long-running tasks).
	 */
	
	/**
	 * Spring cron has 6 fields (sometimes 7 if you include year)
	 * 
	 * "second minute hour day-of-month month day-of-week
"
	 * 
     * Cron expression example: 
     * "0 0 8 * * *" → Run Every day at 8:00 AM
     */

//	@Scheduled(fixedRate = 30000) // Run every 30 seconds, regardless of previous execution time
	@Scheduled(cron = "0 0 8 * * *") // Run every 30 seconds, regardless of previous execution time
	public void generateDailyReport() {
		System.out.println("Generating daily appointment report at : " + LocalDateTime.now());
		
		// Fetch today's appointments using NamedNativeQuery
		List<DailyAppointmentReport> reports = appointmentRepository.getDailySchedule();
		
		reports.forEach(System.out::println);
		
	}

	/**
	 * Fixed Delay (@Scheduled(fixedDelay = …)) 
	 * Runs a task after a fixed delay from the completion of the last execution.
	 * Example → If task takes 5 sec and delay is 10 sec 
	 * → next run = 15 sec after previous start.
	 */
	
	
	@Scheduled(fixedDelay = 60000)   //Run every 60 seconds, but waits until the previous run finishes + 60 sec delay
	public void checkUpcomingAppointment() {
		LocalDateTime now = LocalDateTime.now();
		LocalDateTime nextHour = now.plusHours(1);
		
		List<DailyAppointmentReport> upcoming = appointmentRepository.getAppointmentsBetween(now, nextHour);
		
		if(!upcoming.isEmpty()) {
			System.out.println("Upcoming Appointment within 1 hour :"+upcoming);
		}
	}

}
