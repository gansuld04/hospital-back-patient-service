package com.hospital.patient.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;
// role="Patient" байдаг
@Data
@Document(collection = "users")
public class Patient {
    @Id
    private String id;

    private String firstname;
    private String lastname;
    private String email;
    private String phoneNumber;
    private String role = "Patient";

    // patientSchema талбарууд
    private String type;       // Student, Staff, Teacher
    private String register;
    private String address;
    private String school;
    private String sisiID;
    private String occupation;
    private String education;
    private String birthOfDate;
    private String gender;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}