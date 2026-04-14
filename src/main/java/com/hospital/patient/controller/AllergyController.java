package com.hospital.patient.controller;

import com.hospital.patient.dto.AllergyDto;
import com.hospital.patient.service.AllergyService;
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
@RequestMapping("/api/allergy")
@RequiredArgsConstructor
@Tag(name = "Allergy", description = "Харшлын мэдээлэл удирдах API")
public class AllergyController {

    private final AllergyService allergyService;

    @PostMapping
    @PreAuthorize("hasRole('MedicalStaff') or hasRole('Admin')")
    @Operation(summary = "Харшлын мэдээлэл бүртгэх")
    public ResponseEntity<Map<String, Object>> create(@Valid @RequestBody AllergyDto dto) {
        return ResponseEntity.status(201).body(Map.of(
                "success", true,
                "message", "Харшлын мэдээлэл амжилттай бүртгэгдлээ!",
                "data", allergyService.createAllergy(dto)));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('MedicalStaff') or hasRole('Admin') or hasRole('Patient')")
    @Operation(summary = "Харшлын мэдээлэл ID-аар авах")
    public ResponseEntity<Map<String, Object>> getById(@PathVariable String id) {
        return ResponseEntity.ok(Map.of("success", true, "data", allergyService.getAllergyById(id)));
    }

    @GetMapping("/patient/allergy/{patientId}")
    @PreAuthorize("hasRole('MedicalStaff') or hasRole('Admin')")
    @Operation(summary = "Өвчтөний бүх харшлын мэдээлэл")
    public ResponseEntity<Map<String, Object>> getByPatient(@PathVariable String patientId) {
        List<AllergyDto> list = allergyService.getPatientAllergies(patientId);
        return ResponseEntity.ok(Map.of("success", true, "count", list.size(), "data", list));
    }

    @GetMapping("/my/allergies")
    @PreAuthorize("hasRole('Patient')")
    @Operation(summary = "Өөрийн харшлын мэдээлэл харах")
    public ResponseEntity<Map<String, Object>> getMyAllergies(HttpServletRequest request) {
        String patientId = (String) request.getAttribute("userId");
        List<AllergyDto> list = allergyService.getPatientAllergies(patientId);
        return ResponseEntity.ok(Map.of("success", true, "count", list.size(), "data", list));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('MedicalStaff') or hasRole('Admin')")
    @Operation(summary = "Харшлын мэдээлэл засах")
    public ResponseEntity<Map<String, Object>> update(@PathVariable String id, @RequestBody AllergyDto dto) {
        return ResponseEntity.ok(Map.of("success", true, "data", allergyService.updateAllergy(id, dto)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('MedicalStaff') or hasRole('Admin')")
    @Operation(summary = "Харшлын мэдээлэл устгах")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable String id) {
        allergyService.deleteAllergy(id);
        return ResponseEntity.ok(Map.of("success", true, "message", "Амжилттай устгагдлаа!"));
    }
}