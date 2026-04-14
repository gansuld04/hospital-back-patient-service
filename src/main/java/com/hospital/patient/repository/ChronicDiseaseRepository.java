package com.hospital.patient.repository;

import com.hospital.patient.model.ChronicDisease;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ChronicDiseaseRepository extends MongoRepository<ChronicDisease, String> {
    List<ChronicDisease> findByPatient(String patientId);
    List<ChronicDisease> findByPatientOrderByDiagnosisDateDesc(String patientId);
}