package com.hms.backend.service;

import java.util.List;
import java.util.UUID;

import com.hms.backend.dto.DoctorRequestDTO;
import com.hms.backend.dto.DoctorResponseDTO;

public interface DoctorService {

	// Save Doctor.
	public DoctorResponseDTO save(DoctorRequestDTO requestDTO);

	// Find Doctor By Id.
	public DoctorResponseDTO findById(UUID uuid);

	// Update Doctor By Id.
	public DoctorResponseDTO updateById(UUID uuid, DoctorRequestDTO requestDTO);
	
	// Delete Doctor By Id.
	public void deleteById(UUID uuid);
	
	// Find All Doctors.
	public List<DoctorResponseDTO> findAll();
}