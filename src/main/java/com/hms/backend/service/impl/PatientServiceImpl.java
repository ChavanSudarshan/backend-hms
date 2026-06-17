package com.hms.backend.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.hms.backend.dto.PatientRequestDTO;
import com.hms.backend.dto.PatientResponseDTO;
import com.hms.backend.entity.Patient;
import com.hms.backend.mapper.PatientMapper;
import com.hms.backend.repository.PatientRepository;
import com.hms.backend.service.PatientService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService{

//	private final Patient patient;
	
	private final PatientMapper mapper;
	
	private final PatientRepository repository;

	@Override
	public PatientResponseDTO savePatient(PatientRequestDTO dto) {
		Patient patient = mapper.toEntity(dto);
		Patient entity = repository.save(patient);
		return mapper.toResponseDTO(entity);
	}

	@Override
	public PatientResponseDTO getPatientById(UUID uuid) {
		Patient entity = repository.findById(uuid)
				.orElseThrow(() -> new RuntimeException("Patient not found with Id: " + uuid));
		return mapper.toResponseDTO(entity);
	}

	@Override
	public PatientResponseDTO updatePatientById(UUID uuid, PatientRequestDTO dto) {
		System.out.println("Update Method Called.....");
		Patient entity = repository.findById(uuid)
				.orElseThrow(() -> new RuntimeException("Patient not found with Id: " + uuid));
		entity.setAddress(dto.getAddress());
		entity.setBloodGroup(dto.getBloodGroup());
		entity.setContactNumber(dto.getContactNumber());
		entity.setDateOfBirth(dto.getDateOfBirth());
		entity.setEmail(dto.getEmail());
		entity.setFullName(dto.getFullName());
		entity.setGender(dto.getGender());
		
		Patient updatedPatient = repository.save(entity);
		return mapper.toResponseDTO(updatedPatient);
	}

	@Override
	public void deletePatientById(UUID uuid) {
		Patient patient = repository.findById(uuid)
				.orElseThrow(() -> new RuntimeException("Patient not found with Id: " + uuid));
		repository.delete(patient);
	}

	@Override
	public List<PatientResponseDTO> getAllPatients() {
		List<Patient> patients = repository.findAll();
		return mapper.toListOfPatients(patients);
	}

}
