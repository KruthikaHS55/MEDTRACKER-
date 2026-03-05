// package com.medtracker.medtracker.model;

// import jakarta.persistence.*;
// import java.time.LocalDateTime;

// @Entity
// @Table(name = "notifications")
// public class Notification {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     private Long patientId;

//     private String message;

//     private Boolean isRead = false;

//     private LocalDateTime createdAt;

//     public Notification() {}

//     public Long getId() { return id; }

//     public Long getPatientId() { return patientId; }
//     public void setPatientId(Long patientId) { this.patientId = patientId; }

//     public String getMessage() { return message; }
//     public void setMessage(String message) { this.message = message; }

//     public Boolean getIsRead() { return isRead; }
//     public void setIsRead(Boolean isRead) { this.isRead = isRead; }

//     public LocalDateTime getCreatedAt() { return createdAt; }
//     public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
// }



package com.medtracker.medtracker.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long patientId;

    private String message;

    private Boolean isRead = false;

    private LocalDateTime createdAt;

    // Medication reminder support
    private Boolean taken = false;

    private LocalDateTime snoozeUntil;

    private Long medicationId;

    public Notification() {}

    public Long getId() {
        return id;
    }

    public Long getPatientId() {
        return patientId;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Boolean getIsRead() {
        return isRead;
    }

    public void setIsRead(Boolean isRead) {
        this.isRead = isRead;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Boolean getTaken() {
        return taken;
    }

    public void setTaken(Boolean taken) {
        this.taken = taken;
    }

    public LocalDateTime getSnoozeUntil() {
        return snoozeUntil;
    }

    public void setSnoozeUntil(LocalDateTime snoozeUntil) {
        this.snoozeUntil = snoozeUntil;
    }

    public Long getMedicationId() {
        return medicationId;
    }

    public void setMedicationId(Long medicationId) {
        this.medicationId = medicationId;
    }
}