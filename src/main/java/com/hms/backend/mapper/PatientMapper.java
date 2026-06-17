package com.hms.backend.mapper;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.hms.backend.dto.PatientRequestDTO;
import com.hms.backend.dto.PatientResponseDTO;
import com.hms.backend.entity.Patient;

@Component
public class PatientMapper {

	// Request DTO to Entity.
	public Patient toEntity(PatientRequestDTO dto) {

		Patient patient = new Patient();
		patient.setAddress(dto.getAddress());
		patient.setBloodGroup(dto.getBloodGroup());
		patient.setContactNumber(dto.getContactNumber());
		patient.setDateOfBirth(dto.getDateOfBirth());
		patient.setEmail(dto.getEmail());
		patient.setFullName(dto.getFullName());
		patient.setGender(dto.getGender());
		
		return patient;
	}
	
	// Entity to Response DTO
	public PatientResponseDTO toResponseDTO(Patient patient) {
		PatientResponseDTO patientResponseDTO = new PatientResponseDTO();
		
		patientResponseDTO.setAddress(patient.getAddress());
		patientResponseDTO.setBloodGroup(patient.getBloodGroup());
		patientResponseDTO.setContactNumber(patient.getContactNumber());
		patientResponseDTO.setDateOfBirth(patient.getDateOfBirth());
		patientResponseDTO.setEmail(patient.getEmail());
		patientResponseDTO.setFullName(patient.getFullName());
		patientResponseDTO.setGender(patient.getGender());
		patientResponseDTO.setPatientId(patient.getPatientId());
		
		return patientResponseDTO;
	}
	
	// To List of Response DTOs
	public List<PatientResponseDTO> toListOfPatients(List<Patient> patients){
		List<PatientResponseDTO> responseList = new ArrayList<>();

		for (Patient patient : patients) {
			responseList.add(toResponseDTO(patient));
		}
		
		return responseList;
	}
}
