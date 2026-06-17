package com.hms.backend.entity;

import java.time.LocalDate;
import java.util.UUID;

import com.hms.backend.enums.Gender;
import com.hms.backend.enums.BloodGroup;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "tbl_patient")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Patient {

	@Id
	@Column(name = "patient_id")
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID patientId;
	
	@Column(name = "full_name")
	private String fullName;
	
	@Enumerated(EnumType.STRING)
	private Gender gender;
	
	@Column(name = "date_of_birth")
	private LocalDate dateOfBirth;
	
	@Column(name = "blood_group")
	@Enumerated(EnumType.STRING)
	private BloodGroup bloodGroup;
	
	@Column(name = "contact_number")
	private String contactNumber;
	
	private String email;
	
	private String address;
}
