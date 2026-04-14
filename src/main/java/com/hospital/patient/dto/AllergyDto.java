package com.hospital.patient.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import java.time.LocalDate;

@Data
public class AllergyDto {
    private String id;

    @JsonProperty("allergy_name")      
    @NotBlank(message = "Харшлын нэр оруулна уу")
    private String allergyName;

    @Pattern(regexp = "mild|moderate|severe",
             message = "mild, moderate, severe гэсэн утгуудын нэгийг сонгоно уу")
    private String severity;

    private String reaction;

    @JsonProperty("date_of_onset") 
    private LocalDate dateOfOnset;

    private String patient;
}