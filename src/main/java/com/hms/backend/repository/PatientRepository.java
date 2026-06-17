package com.hms.backend.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hms.backend.entity.Patient;

public interface PatientRepository extends JpaRepository<Patient, UUID>{

}
