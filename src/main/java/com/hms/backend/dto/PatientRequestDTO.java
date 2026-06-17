package com.hms.backend.dto;

import java.time.LocalDate;

import org.springframework.stereotype.Component;

import com.hms.backend.enums.BloodGroup;
import com.hms.backend.enums.Gender;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Component
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PatientRequestDTO {
	
	@NotBlank
	private String fullName;
	
	@NotNull
	private Gender gender;
	
	@NotNull
	private LocalDate dateOfBirth;
	
	private BloodGroup bloodGroup;
	
	@NotNull
	private String contactNumber;
	
	@NotNull
	private String email;
	
	private String address;
}