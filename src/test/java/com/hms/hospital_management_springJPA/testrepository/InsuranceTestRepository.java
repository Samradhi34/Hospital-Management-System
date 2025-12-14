package com.hms.hospital_management_springJPA.testrepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hms.entity.Insurance;

public interface InsuranceTestRepository extends JpaRepository<Insurance, Long>{

}
