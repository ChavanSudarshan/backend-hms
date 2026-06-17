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

import com.hms.backend.dto.DoctorRequestDTO;
import com.hms.backend.dto.DoctorResponseDTO;
import com.hms.backend.service.DoctorService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/doctors")
public class DoctorController {

	private final DoctorService doctorService;

	// Save Doctor.
	@PostMapping
	public ResponseEntity<DoctorResponseDTO> saveDoctor(@Valid @RequestBody DoctorRequestDTO dto) {
		DoctorResponseDTO response = doctorService.save(dto);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	// Find Doctor By Id.
	@GetMapping("/{id}")
	public ResponseEntity<DoctorResponseDTO> findDoctorById(@PathVariable("id") UUID uuid) {
		return ResponseEntity.status(HttpStatus.OK).body(doctorService.findById(uuid));
	}

	// Update Doctor By Id.
	@PutMapping("/{uuid}")
	public ResponseEntity<DoctorResponseDTO> updateById(@PathVariable UUID uuid,
			@Valid @RequestBody DoctorRequestDTO dto) {
		DoctorResponseDTO updatedResponse = doctorService.updateById(uuid, dto);
		return ResponseEntity.status(HttpStatus.OK).body(updatedResponse);
	}

	//Delete Doctor By Id.
	@DeleteMapping("/{uuid}")
	public ResponseEntity<String> deleteById(@PathVariable UUID uuid) {
	    doctorService.deleteById(uuid);
	    return ResponseEntity.ok("Doctor deleted successfully.");
	}
	
	// Find All Doctors.
	@GetMapping
	public ResponseEntity<List<DoctorResponseDTO>> findAllDoctors() {
		List<DoctorResponseDTO> doctors = doctorService.findAll();
		return ResponseEntity.status(HttpStatus.OK).body(doctors);
	}
}