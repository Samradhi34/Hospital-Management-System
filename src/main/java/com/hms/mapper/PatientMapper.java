package com.hms.mapper;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import com.hms.dto.PatientDTO;
import com.hms.entity.PatientEntity;

@Component
public class PatientMapper {
	
	//Convert Entity to DTO

	public static PatientDTO toDTO(PatientEntity patientEntity) {
		
		if(patientEntity == null) return null;
		
		PatientDTO dto = new PatientDTO();
		
		BeanUtils.copyProperties(patientEntity, dto);
		
		return dto;
		
	}
	
	
	//Convert DTO to entity
	
	public static PatientEntity toEntity(PatientDTO patientDTO) {
		
		if(patientDTO == null) return null;
		
		PatientEntity entity = new PatientEntity();
		
		BeanUtils.copyProperties(patientDTO, entity);;
		
		return entity;
		
	}
	

}
