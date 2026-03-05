package com.medtracker.medtracker.repository;

import com.medtracker.medtracker.model.PrescriptionHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PrescriptionHistoryRepository extends JpaRepository<PrescriptionHistory, Long> {

    List<PrescriptionHistory> findByPrescriptionId(Long prescriptionId);
}