package com.hospital.patient.service;

import com.hospital.patient.dto.ChronicDiseaseDto;
import com.hospital.patient.model.ChronicDisease;
import com.hospital.patient.repository.ChronicDiseaseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ChronicDiseaseService {

    private final ChronicDiseaseRepository chronicDiseaseRepository;

    public ChronicDiseaseDto create(ChronicDiseaseDto dto) {
        ChronicDisease cd = new ChronicDisease();
        cd.setName(dto.getName());
        cd.setDescription(dto.getDescription());
        cd.setDiagnosisDate(dto.getDiagnosisDate());
        cd.setStatus(dto.getStatus());
        cd.setPatient(dto.getPatient());
        cd.setCreatedAt(LocalDateTime.now());
        cd.setUpdatedAt(LocalDateTime.now());
        return toDto(chronicDiseaseRepository.save(cd));
    }

    public ChronicDiseaseDto getById(String id) {
        return toDto(chronicDiseaseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Архаг өвчний мэдээлэл олдсонгүй!")));
    }

    public List<ChronicDiseaseDto> getByPatient(String patientId) {
        return chronicDiseaseRepository.findByPatientOrderByDiagnosisDateDesc(patientId)
                .stream().map(this::toDto).collect(Collectors.toList());
    }

    public ChronicDiseaseDto update(String id, ChronicDiseaseDto dto) {
        ChronicDisease cd = chronicDiseaseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Архаг өвчний мэдээлэл олдсонгүй!"));
        if (dto.getName() != null) cd.setName(dto.getName());
        if (dto.getDescription() != null) cd.setDescription(dto.getDescription());
        if (dto.getDiagnosisDate() != null) cd.setDiagnosisDate(dto.getDiagnosisDate());
        if (dto.getStatus() != null) cd.setStatus(dto.getStatus());
        cd.setUpdatedAt(LocalDateTime.now());
        return toDto(chronicDiseaseRepository.save(cd));
    }

    public void delete(String id) {
        chronicDiseaseRepository.deleteById(id);
    }

    private ChronicDiseaseDto toDto(ChronicDisease cd) {
        ChronicDiseaseDto dto = new ChronicDiseaseDto();
        dto.setId(cd.getId());
        dto.setName(cd.getName());
        dto.setDescription(cd.getDescription());
        dto.setDiagnosisDate(cd.getDiagnosisDate());
        dto.setStatus(cd.getStatus());
        dto.setPatient(cd.getPatient());
        return dto;
    }
}