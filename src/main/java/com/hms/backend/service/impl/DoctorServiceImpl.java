package com.hms.backend.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.hms.backend.dto.DoctorRequestDTO;
import com.hms.backend.dto.DoctorResponseDTO;
import com.hms.backend.entity.Doctor;
import com.hms.backend.mapper.DoctorMapper;
import com.hms.backend.repository.DoctorRepository;
import com.hms.backend.service.DoctorService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DoctorServiceImpl implements DoctorService{

	private final DoctorRepository repository;
	
	private final DoctorMapper mapper;
	
	// Save Doctor.
	public DoctorResponseDTO save(DoctorRequestDTO requestDTO){
		Doctor doctor = mapper.toEntity(requestDTO);
		Doctor entity = repository.save(doctor);
		return mapper.toResponseDto(entity);
	}
	
	//Find Doctor By Id.
	public DoctorResponseDTO findById(UUID uuid) {
		Doctor doctor = repository.findById(uuid)
				.orElseThrow(()-> new RuntimeException("Doctor not found with id: " + uuid));
		return mapper.toResponseDto(doctor);
	}
	
	// Update Doctor By Id.
	public DoctorResponseDTO updateById(UUID uuid, DoctorRequestDTO requestDTO) {
		Doctor doctor = repository.findById(uuid)
				.orElseThrow(()-> new RuntimeException("Doctor not found with id: " + uuid));

			doctor.setFullName(requestDTO.getFullName());
			doctor.setSpecialization(requestDTO.getSpecialization());
			doctor.setQualification(requestDTO.getQualification());
			doctor.setExperienceYears(requestDTO.getExperienceYears());
			doctor.setContactNumber(requestDTO.getContactNumber());
			doctor.setEmail(requestDTO.getEmail());
			repository.save(doctor);
			return mapper.toResponseDto(doctor);
		
	}

	// Delete Doctor.
	public void deleteById(UUID uuid) {
	    Doctor doctor = repository.findById(uuid)
	            .orElseThrow(() -> new RuntimeException("Doctor not found with id: " + uuid));
	    repository.delete(doctor);
	}

	// Find All Doctors.
	public List<DoctorResponseDTO> findAll() {
		List<Doctor> doctors = repository.findAll();
		return mapper.toListOfDoctors(doctors);
	}
	
}