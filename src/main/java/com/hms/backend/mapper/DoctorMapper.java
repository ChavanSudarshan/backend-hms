package com.hms.backend.mapper;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.hms.backend.dto.DoctorRequestDTO;
import com.hms.backend.dto.DoctorResponseDTO;
import com.hms.backend.entity.Doctor;

@Component
public class DoctorMapper {

	// Convert Object into Entity.
	public Doctor toEntity(DoctorRequestDTO dto) {
		Doctor doctor = new Doctor();
		// doctor.setDoctorId(dto.getDoctorId());
		doctor.setFullName(dto.getFullName());
		doctor.setSpecialization(dto.getSpecialization());
		doctor.setQualification(dto.getQualification());
		doctor.setExperienceYears(dto.getExperienceYears());
		doctor.setContactNumber(dto.getContactNumber());
		doctor.setEmail(dto.getEmail());

		return doctor;
	}

	// Convert Entity to Object.
	public DoctorResponseDTO toResponseDto(Doctor dto) {
		DoctorResponseDTO responseDTO = new DoctorResponseDTO();
		responseDTO.setDoctorId(dto.getDoctorId());
		responseDTO.setFullName(dto.getFullName());
		responseDTO.setSpecialization(dto.getSpecialization());
		responseDTO.setQualification(dto.getQualification());
		responseDTO.setExperienceYears(dto.getExperienceYears());
		responseDTO.setContactNumber(dto.getContactNumber());
		responseDTO.setEmail(dto.getEmail());
		return responseDTO;
	}

	// Convert Entities to Object.
	// List of doctors.
	public List<DoctorResponseDTO> toListOfDoctors(List<Doctor> doctors) {
		 List<DoctorResponseDTO> responseList = new ArrayList<>();
		    for (Doctor doctor : doctors) {
		        responseList.add(toResponseDto(doctor));
		    }
		    return responseList;
	}

}
