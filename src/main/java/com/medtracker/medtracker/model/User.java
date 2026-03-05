package com.medtracker.medtracker.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;

    @Column(unique = true)
    private String email;

    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;

    // =============================
    // PATIENT FIELDS
    // =============================
    private String bloodGroup;
    private String allergies;
    private String chronicDiseases;
    private String emergencyContact;

    // =============================
    // DOCTOR FIELDS
    // =============================
    private String medicalLicenseNumber;
    private String specialization;
    private String hospitalName;
    private Integer experienceYears;

    // =============================
    // PHARMACIST FIELDS
    // =============================
    private String shopName;
    private String shopLicenseNumber;
    private String shopAddress;
}
