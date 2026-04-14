package com.hospital.patient.service;

import com.hospital.patient.dto.PatientDto;
import com.hospital.patient.model.Patient;
import com.hospital.patient.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

    // Монолитын listPatients()
    public List<PatientDto> getAllPatients() {
        return patientRepository.findAllPatients()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    // Монолитын getPatient(id)
    public PatientDto getPatientById(String id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Үйлчлүүлэгч олдсонгүй!"));

        // Зөвхөн Patient role шалгана
        if (!"Patient".equals(patient.getRole())) {
            throw new RuntimeException("Үйлчлүүлэгч олдсонгүй!");
        }

        return toDto(patient);
    }

    // Монолитын updatePatient(id, updateData)
    public PatientDto updatePatient(String id, PatientDto dto) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Үйлчлүүлэгч олдсонгүй!"));

        if (dto.getFirstname() != null) patient.setFirstname(dto.getFirstname());
        if (dto.getLastname() != null) patient.setLastname(dto.getLastname());
        if (dto.getPhoneNumber() != null) patient.setPhoneNumber(dto.getPhoneNumber());
        if (dto.getAddress() != null) patient.setAddress(dto.getAddress());
        if (dto.getOccupation() != null) patient.setOccupation(dto.getOccupation());
        if (dto.getGender() != null) patient.setGender(dto.getGender());

        return toDto(patientRepository.save(patient));
    }

    // Монолитын removePatient(id)
    public void deletePatient(String id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Үйлчлүүлэгч олдсонгүй!"));
        patientRepository.delete(patient);
    }

    // Монолитын toPublicPatient() formatter
    private PatientDto toDto(Patient patient) {
        PatientDto dto = new PatientDto();
        dto.setId(patient.getId());
        dto.setFirstname(patient.getFirstname());
        dto.setLastname(patient.getLastname());
        dto.setEmail(patient.getEmail());
        dto.setPhoneNumber(patient.getPhoneNumber());
        dto.setRole(patient.getRole());
        dto.setType(patient.getType());
        dto.setRegister(patient.getRegister());
        dto.setAddress(patient.getAddress());
        dto.setSchool(patient.getSchool());
        dto.setSisiID(patient.getSisiID());
        dto.setGender(patient.getGender());
        dto.setBirthOfDate(patient.getBirthOfDate());
        return dto;
    }
}