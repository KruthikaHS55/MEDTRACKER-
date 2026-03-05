package com.medtracker.medtracker.controller;

import com.medtracker.medtracker.model.Medication;
import com.medtracker.medtracker.repository.MedicationRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medications")
@CrossOrigin("*")
public class MedicationController {

    @Autowired
    private MedicationRepository medicationRepository;


    // ADD MEDICATION
    @PostMapping("/add")
    public Medication addMedication(@RequestBody Medication medication){
        return medicationRepository.save(medication);
    }


    // GET PATIENT MEDICATIONS
    @GetMapping("/patient/{patientId}")
    public List<Medication> getPatientMedications(@PathVariable Long patientId){
        return medicationRepository.findByPatientId(patientId);
    }
}