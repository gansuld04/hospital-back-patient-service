package com.hospital.patient.repository;

import com.hospital.patient.model.Allergy;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AllergyRepository extends MongoRepository<Allergy, String> {
    List<Allergy> findByPatientOrderByDateOfOnsetDesc(String patientId);
    List<Allergy> findByPatient(String patientId);
}