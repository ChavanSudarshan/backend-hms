package com.hms.backend.dto;

import org.springframework.stereotype.Component;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Component
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DoctorRequestDTO {
	
	//private UUID doctorId;
	
	@NotBlank
	private String fullName;
	
	private String specialization;
	
	private String qualification;
	
	private Integer experienceYears;
	
	@NotNull
	private String contactNumber;
	
	@Email
	private String email;
}
