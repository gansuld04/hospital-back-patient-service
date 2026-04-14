package com.hospital.patient.service;

import com.hospital.patient.dto.AllergyDto;
import com.hospital.patient.model.Allergy;
import com.hospital.patient.repository.AllergyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AllergyService {

    private final AllergyRepository allergyRepository;

    public AllergyDto createAllergy(AllergyDto dto) {
        Allergy allergy = new Allergy();
        allergy.setAllergyName(dto.getAllergyName());
        allergy.setSeverity(dto.getSeverity());
        allergy.setReaction(dto.getReaction());
        allergy.setDateOfOnset(dto.getDateOfOnset());
        allergy.setPatient(dto.getPatient());
        allergy.setCreatedAt(LocalDateTime.now());
        allergy.setUpdatedAt(LocalDateTime.now());
        return toDto(allergyRepository.save(allergy));
    }

    public AllergyDto getAllergyById(String id) {
        return toDto(allergyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Харшлын мэдээлэл олдсонгүй!")));
    }

    public List<AllergyDto> getPatientAllergies(String patientId) {
        return allergyRepository.findByPatientOrderByDateOfOnsetDesc(patientId)
                .stream().map(this::toDto).collect(Collectors.toList());
    }

    public AllergyDto updateAllergy(String id, AllergyDto dto) {
        Allergy allergy = allergyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Харшлын мэдээлэл олдсонгүй!"));
        if (dto.getAllergyName() != null) allergy.setAllergyName(dto.getAllergyName());
        if (dto.getSeverity() != null) allergy.setSeverity(dto.getSeverity());
        if (dto.getReaction() != null) allergy.setReaction(dto.getReaction());
        if (dto.getDateOfOnset() != null) allergy.setDateOfOnset(dto.getDateOfOnset());
        allergy.setUpdatedAt(LocalDateTime.now());
        return toDto(allergyRepository.save(allergy));
    }

    public void deleteAllergy(String id) {
        allergyRepository.deleteById(id);
    }

    private AllergyDto toDto(Allergy a) {
        AllergyDto dto = new AllergyDto();
        dto.setId(a.getId());
        dto.setAllergyName(a.getAllergyName());
        dto.setSeverity(a.getSeverity());
        dto.setReaction(a.getReaction());
        dto.setDateOfOnset(a.getDateOfOnset());
        dto.setPatient(a.getPatient());
        return dto;
    }
}