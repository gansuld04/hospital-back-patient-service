package com.hospital.patient.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Document(collection = "chronicdiseases")
public class ChronicDisease {

    @Id
    private String id;

    private String name;

    private String description;

    @Field("diagnosis_date")
    private LocalDate diagnosisDate;

    private String status;       // active, controlled, resolved

    private String patient;      // Patient ObjectId

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}