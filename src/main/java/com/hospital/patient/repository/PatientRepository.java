package com.hospital.patient.repository;

import com.hospital.patient.model.Patient;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.List;

public interface PatientRepository extends MongoRepository<Patient, String> {
    // Монолитын listAllPatients() - role="Patient" шүүнэ
    @Query("{'role': 'Patient'}")
    List<Patient> findAllPatients();
}