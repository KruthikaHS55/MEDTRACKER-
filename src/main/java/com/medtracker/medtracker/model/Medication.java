package com.medtracker.medtracker.model;

import jakarta.persistence.*;
import java.time.LocalTime;

@Entity
@Table(name="medications")
public class Medication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long patientId;

    private String medicineName;

    private String reminderType; 
    // DAILY / ALTERNATE / CUSTOM

    private LocalTime reminderTime;

    private String notes;

    public Medication(){}

    public Long getId(){ return id; }

    public Long getPatientId(){ return patientId; }
    public void setPatientId(Long patientId){ this.patientId = patientId; }

    public String getMedicineName(){ return medicineName; }
    public void setMedicineName(String medicineName){ this.medicineName = medicineName; }

    public String getReminderType(){ return reminderType; }
    public void setReminderType(String reminderType){ this.reminderType = reminderType; }

    public LocalTime getReminderTime(){ return reminderTime; }
    public void setReminderTime(LocalTime reminderTime){ this.reminderTime = reminderTime; }

    public String getNotes(){ return notes; }
    public void setNotes(String notes){ this.notes = notes; }
}