package com.hospital.patient.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Document(collection = "allergies")
public class Allergy {

    @Id
    private String id;

    // MongoDB-д "allergy_name" гэж хадгалагдсан бол @Field нэмнэ
    @Field("allergy_name")
    private String allergyName;

    private String severity;  

    private String reaction;

    @Field("date_of_onset")
    private LocalDate dateOfOnset;

    private String patient;    // Patient ObjectId

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}