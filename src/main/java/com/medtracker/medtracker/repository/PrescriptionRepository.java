package com.medtracker.medtracker.repository;

import com.medtracker.medtracker.model.Prescription;
import com.medtracker.medtracker.model.PrescriptionStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PrescriptionRepository extends JpaRepository<Prescription, Long> {

    // 🔹 Get all prescriptions for a specific patient
    List<Prescription> findByPatientId(Long patientId);

    // 🔹 Get all prescriptions created by a specific doctor
    List<Prescription> findByDoctorId(Long doctorId);

    // 🔹 Get prescriptions by status (PENDING / APPROVED)
    List<Prescription> findByStatus(PrescriptionStatus status);
}
