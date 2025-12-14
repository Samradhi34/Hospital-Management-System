package com.hms.hospital_management_springJPA.testrepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hms.entity.Appointment;
import com.hms.model.AppointmentId;

public interface AppointmentTestRepository extends JpaRepository<Appointment, AppointmentId>{

}
