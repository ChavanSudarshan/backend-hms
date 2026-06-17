package com.hms.backend.dto;

import java.time.LocalDate;
import java.util.UUID;

import org.springframework.stereotype.Component;

import com.hms.backend.enums.BloodGroup;
import com.hms.backend.enums.Gender;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Component
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PatientResponseDTO {

	private UUID patientId;
	
	private String fullName;
	
	private Gender gender;
	
	private LocalDate dateOfBirth;
	
	private BloodGroup bloodGroup;
	
	private String contactNumber;
	
	private String email;
	
	private String address;
}
