package com.hms.hospital_management_springJPA.testrepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hms.entity.PatientEntity;

public interface PatientTestRepository extends JpaRepository<PatientEntity, Long>{

}
