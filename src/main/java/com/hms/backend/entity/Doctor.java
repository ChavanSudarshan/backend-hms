package com.hms.backend.entity;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "tbl_doctor")
public class Doctor {

	@Id
	@Column(name = "doctor_id")
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID doctorId;
	
	@Column(name = "full_name")
	private String fullName;
	
	private String specialization;
	
	private String qualification;
	
	@Column(name = "experience_years")
	private Integer experienceYears;
	
	@Column(name = "contact_number", unique = true)
	private String contactNumber;
	
	@Column(unique = true)
	private String email;
	
}