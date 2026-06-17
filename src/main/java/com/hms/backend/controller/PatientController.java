package com.hms.backend.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hms.backend.dto.PatientRequestDTO;
import com.hms.backend.dto.PatientResponseDTO;
import com.hms.backend.service.PatientService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
public class PatientController {

	private final PatientService patientService;
	
	// Save Patient.
	@PostMapping
	public ResponseEntity<PatientResponseDTO> savePatient(@Valid @RequestBody PatientRequestDTO dto){
		PatientResponseDTO patientResponseDTO = patientService.savePatient(dto);
		return ResponseEntity.status(HttpStatus.CREATED).body(patientResponseDTO);
	}
	
	// Get Patient By Id.
	@GetMapping("/{uuid}")
	public ResponseEntity<PatientResponseDTO> findById(@PathVariable UUID uuid){
		PatientResponseDTO patientResponseDTO = patientService.getPatientById(uuid);
		return ResponseEntity.status(HttpStatus.OK).body(patientResponseDTO);
	}
	
	// Update Patient By Id.
	@PutMapping("/{uuid}")
	public ResponseEntity<PatientResponseDTO> updatePatient(@PathVariable UUID uuid, @Valid @RequestBody PatientRequestDTO dto){
		PatientResponseDTO uodatedPatient = patientService.updatePatientById(uuid, dto);
		return ResponseEntity.status(HttpStatus.OK).body(uodatedPatient);
	}
	
	// Delete Patient.
	@DeleteMapping("/{uuid}")
	public ResponseEntity<String> deletePatient(@PathVariable UUID uuid){
		patientService.deletePatientById(uuid);
		return ResponseEntity.ok("Patient Deleted with Id: " + uuid);
	}
	
	// Get All Patients.
	@GetMapping
	public ResponseEntity<List<PatientResponseDTO>> getAllPatients(){
		List<PatientResponseDTO> patients = patientService.getAllPatients();
		return ResponseEntity.status(HttpStatus.OK).body(patients);
	}
}
