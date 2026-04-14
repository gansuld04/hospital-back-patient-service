package com.hospital.patient.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.time.LocalDate;

@Data
public class ChronicDiseaseDto {
    private String id;

    @NotBlank(message = "Өвчний нэр оруулна уу")
    private String name;

    private String description;
    private LocalDate diagnosisDate;
    private String status;
    private String patient;
}