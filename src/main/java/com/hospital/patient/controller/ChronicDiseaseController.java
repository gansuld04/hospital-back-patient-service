package com.hospital.patient.controller;

import com.hospital.patient.dto.ChronicDiseaseDto;
import com.hospital.patient.service.ChronicDiseaseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/chronicdisease")
@RequiredArgsConstructor
@Tag(name = "ChronicDisease", description = "Архаг өвчний мэдээлэл удирдах API")
public class ChronicDiseaseController {

    private final ChronicDiseaseService chronicDiseaseService;

    @PostMapping
    @PreAuthorize("hasRole('MedicalStaff') or hasRole('Admin')")
    @Operation(summary = "Архаг өвчний мэдээлэл бүртгэх")
    public ResponseEntity<Map<String, Object>> create(@Valid @RequestBody ChronicDiseaseDto dto) {
        return ResponseEntity.status(201).body(Map.of(
                "success", true,
                "message", "Архаг өвчний мэдээлэл амжилттай бүртгэгдлээ!",
                "data", chronicDiseaseService.create(dto)));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('MedicalStaff') or hasRole('Admin') or hasRole('Patient')")
    @Operation(summary = "Архаг өвчний мэдээлэл ID-аар авах")
    public ResponseEntity<Map<String, Object>> getById(@PathVariable String id) {
        return ResponseEntity.ok(Map.of("success", true, "data", chronicDiseaseService.getById(id)));
    }

    @GetMapping("/patient/{patientId}")
    @PreAuthorize("hasRole('MedicalStaff') or hasRole('Admin')")
    @Operation(summary = "Өвчтөний бүх архаг өвчний мэдээлэл")
    public ResponseEntity<Map<String, Object>> getByPatient(@PathVariable String patientId) {
        List<ChronicDiseaseDto> list = chronicDiseaseService.getByPatient(patientId);
        return ResponseEntity.ok(Map.of("success", true, "count", list.size(), "data", list));
    }

    @GetMapping("/my/diseases")
    @PreAuthorize("hasRole('Patient')")
    @Operation(summary = "Өөрийн архаг өвчний мэдээлэл харах")
    public ResponseEntity<Map<String, Object>> getMyDiseases(HttpServletRequest request) {
        String patientId = (String) request.getAttribute("userId");
        List<ChronicDiseaseDto> list = chronicDiseaseService.getByPatient(patientId);
        return ResponseEntity.ok(Map.of("success", true, "count", list.size(), "data", list));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('MedicalStaff') or hasRole('Admin')")
    @Operation(summary = "Архаг өвчний мэдээлэл засах")
    public ResponseEntity<Map<String, Object>> update(@PathVariable String id,
                                                       @RequestBody ChronicDiseaseDto dto) {
        return ResponseEntity.ok(Map.of("success", true, "data", chronicDiseaseService.update(id, dto)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('MedicalStaff') or hasRole('Admin')")
    @Operation(summary = "Архаг өвчний мэдээлэл устгах")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable String id) {
        chronicDiseaseService.delete(id);
        return ResponseEntity.ok(Map.of("success", true, "message", "Амжилттай устгагдлаа!"));
    }
}