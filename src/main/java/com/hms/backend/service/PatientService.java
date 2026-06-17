package com.hms.backend.service;

import java.util.List;
import java.util.UUID;

import com.hms.backend.dto.PatientRequestDTO;
import com.hms.backend.dto.PatientResponseDTO;

public interface PatientService {

	// Save Patient.
	public PatientResponseDTO savePatient(PatientRequestDTO dto);
	
	// Get Patient By Id.
	public PatientResponseDTO getPatientById(UUID uuid);
	
	// Update Patient By Id.
	public PatientResponseDTO updatePatientById(UUID uuid, PatientRequestDTO dto);
	
	// Delete Patient By Id.
	public void deletePatientById(UUID uuid);
	
	// Get All Patients.
	public List<PatientResponseDTO> getAllPatients();
}
