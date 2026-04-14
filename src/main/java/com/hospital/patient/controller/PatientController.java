package com.hospital.patient.controller;

import com.hospital.patient.dto.PatientDto;
import com.hospital.patient.service.PatientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/patient")
@RequiredArgsConstructor
@Tag(name = "Patient", description = "Өвчтөний мэдээлэл удирдах API")
@SecurityRequirement(name = "bearerAuth")
public class PatientController {

    private final PatientService patientService;

    // Монолитын: GET /api/patient/view
    @GetMapping("/view")
    @PreAuthorize("hasRole('Admin') or hasRole('MedicalStaff')")
    @Operation(summary = "Бүх өвчтөний жагсаалт")
    public ResponseEntity<Map<String, Object>> getAllPatients() {
        List<PatientDto> patients = patientService.getAllPatients();
        return ResponseEntity.ok(Map.of(
                "message", "Read successfully!",
                "count", patients.size(),
                "patients", patients
        ));
    }

    // Монолитын: GET /api/patient/:id
    @GetMapping("/{id}")
    @PreAuthorize("hasRole('Admin') or hasRole('MedicalStaff')")
    @Operation(summary = "Өвчтөний мэдээлэл ID-аар авах")
    public ResponseEntity<Map<String, Object>> getPatientById(@PathVariable String id) {
        PatientDto patient = patientService.getPatientById(id);
        return ResponseEntity.ok(Map.of("message", "Success", "patient", patient));
    }

    // Монолитын: PUT /api/patient/:id
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('Admin') or hasRole('MedicalStaff')")
    @Operation(summary = "Өвчтөний мэдээлэл шинэчлэх")
    public ResponseEntity<Map<String, Object>> updatePatient(
            @PathVariable String id,
            @RequestBody PatientDto dto) {
        PatientDto updated = patientService.updatePatient(id, dto);
        return ResponseEntity.ok(Map.of("message", "Patient updated", "patient", updated));
    }

    // Монолитын: DELETE /api/patient/:id
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('Admin') or hasRole('MedicalStaff')")
    @Operation(summary = "Өвчтөний мэдээлэл устгах")
    public ResponseEntity<Map<String, String>> deletePatient(@PathVariable String id) {
        patientService.deletePatient(id);
        return ResponseEntity.ok(Map.of("message", "Үйлчлүүлэгч амжилттай устгагдлаа"));
    }
}