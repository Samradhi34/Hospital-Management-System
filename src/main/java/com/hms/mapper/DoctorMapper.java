package com.hms.mapper;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import com.hms.dto.DoctorDTO;
import com.hms.entity.Doctor;

@Component
public class DoctorMapper {
	
	//Convert Entity to DTO
	public DoctorDTO entityToDTO(Doctor doctorEntity) {
		DoctorDTO doctorDTO = new DoctorDTO();
		BeanUtils.copyProperties(doctorEntity, doctorDTO);
		return doctorDTO;
	}
	
	//Convert DTO to Entity
	public Doctor dtoToEntity(DoctorDTO doctorDTO) {
		Doctor doctorEntity = new Doctor();
		BeanUtils.copyProperties(doctorDTO, doctorEntity);
		return doctorEntity;
	}

}
