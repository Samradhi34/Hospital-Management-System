package com.hms.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.hms.dto.DailyAppointmentReport;
import com.hms.entity.Appointment;
import com.hms.model.AppointmentId;

public interface AppointmentRepository extends JpaRepository<Appointment, AppointmentId> {

	@Query(name = "Appointment.getDailySchedule", nativeQuery = true)
	List<DailyAppointmentReport> fetchTodayAppointments();

	/**
	 * 
	 * We are doing Projection here. This is a DTO-based projection where we fetch
	 * only selected fields instead of full entities.
	 */

	@Query(value = """

			SELECT new com.hms.hospital_management_springJPA.dto.DailyAppointmentReport(
			  a.appointmentTime,
			  d.name,
			  d.specialization,
			  p.name,
			  p.email,
			  a.reason
			)
			FROM Appointment a
			JOIN a.doctor d
			JOIN a.patient p
			WHERE a.appointmentTime 
			BETWEEN 
			:start AND :end
			ORDER BY
			a.appointmentTime
			"""
	)
	List<DailyAppointmentReport> getAppointmentsBetween(@Param("start") LocalDateTime now,  @Param("end") LocalDateTime nextHour);
	
	@Query(name = "Appointment.getDailySchedule", nativeQuery = true)
    List<DailyAppointmentReport> getDailySchedule();

}
