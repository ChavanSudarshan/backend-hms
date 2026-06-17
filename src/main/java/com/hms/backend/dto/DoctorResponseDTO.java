package com.hms.backend.dto;

import java.util.UUID;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Component
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DoctorResponseDTO {

	private UUID doctorId;
	
	private String fullName;
	
	private String specialization;
	
	private String qualification;
	
	private Integer experienceYears;
	
	private String contactNumber;
	
	private String email;
}
