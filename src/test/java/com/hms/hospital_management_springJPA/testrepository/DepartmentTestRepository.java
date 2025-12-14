package com.hms.hospital_management_springJPA.testrepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hms.entity.Department;

public interface DepartmentTestRepository extends JpaRepository<Department, Long>{

}
