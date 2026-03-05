// package com.medtracker.medtracker.controller;

// import com.medtracker.medtracker.model.*;
// import com.medtracker.medtracker.repository.*;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.web.bind.annotation.*;

// import java.time.LocalDateTime;
// import java.time.temporal.ChronoUnit;
// import java.util.List;

// @RestController
// @RequestMapping("/api/prescriptions")
// @CrossOrigin("*")
// public class PrescriptionController {

//     @Autowired
//     private PrescriptionRepository prescriptionRepository;

//     @Autowired
//     private PrescriptionHistoryRepository historyRepository;


//     // CREATE
//     @PostMapping("/create")
//     public Prescription createPrescription(
//             @RequestParam Long doctorId,
//             @RequestParam Long patientId,
//             @RequestParam String medicines,
//             @RequestParam String dosage,
//             @RequestParam String duration,
//             @RequestParam String instructions
//     ) {

//         Prescription prescription = new Prescription();

//         prescription.setDoctorId(doctorId);
//         prescription.setPatientId(patientId);
//         prescription.setMedicines(medicines);
//         prescription.setDosage(dosage);
//         prescription.setDuration(duration);
//         prescription.setInstructions(instructions);

//         prescription.setStatus(PrescriptionStatus.PENDING);
//         prescription.setCreatedAt(LocalDateTime.now());
//         prescription.setLastUpdatedAt(LocalDateTime.now());

//         // 🔥 AUTO EXPIRY (Example: duration in days)
//         int days = Integer.parseInt(duration.replaceAll("[^0-9]", ""));
//         prescription.setExpiryDate(LocalDateTime.now().plus(days, ChronoUnit.DAYS));

//         return prescriptionRepository.save(prescription);
//     }


//     // GET ALL
//     @GetMapping("/all")
//     public List<Prescription> getAllPrescriptions() {
//         return prescriptionRepository.findAll();
//     }

//     // PATIENT VIEW
//     @GetMapping("/patient/{patientId}")
//     public List<Prescription> getPatientPrescriptions(@PathVariable Long patientId) {
//         return prescriptionRepository.findByPatientId(patientId);
//     }


//     // ADMIN APPROVE
//     @GetMapping("/approve/{id}")
//     public Prescription approvePrescription(@PathVariable Long id) {

//         Prescription p = prescriptionRepository.findById(id)
//                 .orElseThrow(() -> new RuntimeException("Not found"));

//         saveHistory(p);

//         p.setStatus(PrescriptionStatus.APPROVED);
//         p.setVersionNumber(p.getVersionNumber() + 1);
//         p.setLastUpdatedAt(LocalDateTime.now());

//         return prescriptionRepository.save(p);
//     }


//     // PHARMACIST VIEW
//     @GetMapping("/approved")
//     public List<Prescription> getApprovedPrescriptions() {
//         return prescriptionRepository.findByStatus(PrescriptionStatus.APPROVED);
//     }


//     // DISPENSE
//     @GetMapping("/dispense/{id}")
//     public Prescription dispense(@PathVariable Long id) {

//         Prescription p = prescriptionRepository.findById(id)
//                 .orElseThrow(() -> new RuntimeException("Not found"));

//         saveHistory(p);

//         p.setStatus(PrescriptionStatus.DISPENSED);
//         p.setLastUpdatedAt(LocalDateTime.now());

//         return prescriptionRepository.save(p);
//     }


//     // 🔥 RENEW PRESCRIPTION
//     @GetMapping("/renew/{id}")
//     public Prescription renewPrescription(@PathVariable Long id) {

//         Prescription p = prescriptionRepository.findById(id)
//                 .orElseThrow(() -> new RuntimeException("Not found"));

//         saveHistory(p);

//         p.setRenewalCount(p.getRenewalCount() + 1);
//         p.setVersionNumber(p.getVersionNumber() + 1);
//         p.setExpiryDate(LocalDateTime.now().plusDays(30));
//         p.setLastUpdatedAt(LocalDateTime.now());

//         return prescriptionRepository.save(p);
//     }


//     // 🔥 GET HISTORY
//     @GetMapping("/history/{id}")
//     public List<PrescriptionHistory> getHistory(@PathVariable Long id) {
//         return historyRepository.findByPrescriptionId(id);
//     }


//     // 🔥 SAVE HISTORY
//     private void saveHistory(Prescription p) {

//         PrescriptionHistory history = new PrescriptionHistory();

//         history.setPrescriptionId(p.getId());
//         history.setMedicines(p.getMedicines());
//         history.setDosage(p.getDosage());
//         history.setDuration(p.getDuration());
//         history.setInstructions(p.getInstructions());
//         history.setStatus(p.getStatus());
//         history.setVersionNumber(p.getVersionNumber());
//         history.setChangedAt(LocalDateTime.now());

//         historyRepository.save(history);
//     }
// }



package com.medtracker.medtracker.controller;

import com.medtracker.medtracker.model.*;
import com.medtracker.medtracker.repository.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@RestController
@RequestMapping("/api/prescriptions")
@CrossOrigin("*")
public class PrescriptionController {

    @Autowired
    private PrescriptionRepository prescriptionRepository;

    @Autowired
    private PrescriptionHistoryRepository historyRepository;

    @Autowired
    private NotificationRepository notificationRepository;


    // =============================
    // CREATE
    // =============================
    @PostMapping("/create")
    public Prescription createPrescription(
            @RequestParam Long doctorId,
            @RequestParam Long patientId,
            @RequestParam String medicines,
            @RequestParam String dosage,
            @RequestParam String duration,
            @RequestParam String instructions
    ) {

        Prescription prescription = new Prescription();

        prescription.setDoctorId(doctorId);
        prescription.setPatientId(patientId);
        prescription.setMedicines(medicines);
        prescription.setDosage(dosage);
        prescription.setDuration(duration);
        prescription.setInstructions(instructions);

        prescription.setStatus(PrescriptionStatus.PENDING);
        prescription.setCreatedAt(LocalDateTime.now());
        prescription.setLastUpdatedAt(LocalDateTime.now());
        prescription.setVersionNumber(1);
        prescription.setRenewalCount(0);
        prescription.setActive(true);

        // Safe expiry calculation
        try {
            int days = Integer.parseInt(duration.replaceAll("[^0-9]", ""));
            prescription.setExpiryDate(LocalDateTime.now().plus(days, ChronoUnit.DAYS));
        } catch (Exception e) {
            prescription.setExpiryDate(null);
        }

        return prescriptionRepository.save(prescription);
    }


    // =============================
    // UPDATE
    // =============================
    @PostMapping("/update/{id}")
    public Prescription updatePrescription(
            @PathVariable Long id,
            @RequestParam String medicines,
            @RequestParam String dosage,
            @RequestParam String duration,
            @RequestParam String instructions
    ) {

        Prescription existing = prescriptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Prescription not found"));

        saveHistory(existing);

        existing.setMedicines(medicines);
        existing.setDosage(dosage);
        existing.setDuration(duration);
        existing.setInstructions(instructions);
        existing.setStatus(PrescriptionStatus.PENDING);
        existing.setVersionNumber(existing.getVersionNumber() + 1);
        existing.setLastUpdatedAt(LocalDateTime.now());

        try {
            int days = Integer.parseInt(duration.replaceAll("[^0-9]", ""));
            existing.setExpiryDate(LocalDateTime.now().plus(days, ChronoUnit.DAYS));
        } catch (Exception e) {
            existing.setExpiryDate(null);
        }

        return prescriptionRepository.save(existing);
    }


    // =============================
    // PATIENT VIEW (SAFE)
    // =============================
    @GetMapping("/patient/{patientId}")
    public List<Prescription> getPatientPrescriptions(@PathVariable Long patientId) {

        List<Prescription> list = prescriptionRepository.findByPatientId(patientId);

        for (Prescription p : list) {

            try {
                if (p.getExpiryDate() != null &&
                        p.getExpiryDate().isBefore(LocalDateTime.now()) &&
                        p.getStatus() != null &&
                        p.getStatus() != PrescriptionStatus.EXPIRED) {

                    p.setStatus(PrescriptionStatus.EXPIRED);
                    prescriptionRepository.save(p);
                }
            } catch (Exception e) {
                System.out.println("Error processing prescription ID: " + p.getId());
            }
        }

        return list;
    }


    // =============================
    // DOCTOR VIEW
    // =============================
    @GetMapping("/doctor/{doctorId}")
    public List<Prescription> getDoctorPrescriptions(@PathVariable Long doctorId) {
        return prescriptionRepository.findByDoctorId(doctorId);
    }


    // =============================
    // APPROVE
    // =============================
    @GetMapping("/approve/{id}")
    public Prescription approvePrescription(@PathVariable Long id) {

        Prescription p = prescriptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Not found"));

        saveHistory(p);

        p.setStatus(PrescriptionStatus.APPROVED);
        p.setVersionNumber(p.getVersionNumber() + 1);
        p.setLastUpdatedAt(LocalDateTime.now());

        Prescription saved = prescriptionRepository.save(p);

        createNotification(p.getPatientId(),
                "Your prescription #" + p.getId() + " has been APPROVED.");

        return saved;
    }


    // =============================
    // DISPENSE
    // =============================
    @GetMapping("/dispense/{id}")
    public Prescription dispense(@PathVariable Long id) {

        Prescription p = prescriptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Not found"));

        saveHistory(p);

        p.setStatus(PrescriptionStatus.DISPENSED);
        p.setLastUpdatedAt(LocalDateTime.now());

        Prescription saved = prescriptionRepository.save(p);

        createNotification(p.getPatientId(),
                "Your prescription #" + p.getId() + " has been DISPENSED.");

        return saved;
    }


    // =============================
    // RENEW
    // =============================
    @GetMapping("/renew/{id}")
    public Prescription renewPrescription(@PathVariable Long id) {

        Prescription p = prescriptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Not found"));

        saveHistory(p);

        p.setRenewalCount(p.getRenewalCount() + 1);
        p.setVersionNumber(p.getVersionNumber() + 1);
        p.setExpiryDate(LocalDateTime.now().plusDays(30));
        p.setLastUpdatedAt(LocalDateTime.now());

        Prescription saved = prescriptionRepository.save(p);

        createNotification(p.getPatientId(),
                "Your prescription #" + p.getId() + " has been RENEWED.");

        return saved;
    }


    // =============================
    // HISTORY
    // =============================
    @GetMapping("/history/{id}")
    public List<PrescriptionHistory> getHistory(@PathVariable Long id) {
        return historyRepository.findByPrescriptionId(id);
    }


    // =============================
    // SAVE HISTORY
    // =============================
    private void saveHistory(Prescription p) {

        PrescriptionHistory history = new PrescriptionHistory();

        history.setPrescriptionId(p.getId());
        history.setMedicines(p.getMedicines());
        history.setDosage(p.getDosage());
        history.setDuration(p.getDuration());
        history.setInstructions(p.getInstructions());
        history.setStatus(p.getStatus());
        history.setVersionNumber(p.getVersionNumber());
        history.setChangedAt(LocalDateTime.now());

        historyRepository.save(history);
    }
    // =============================
// ADMIN - GET ALL
// =============================
@GetMapping("/all")
public List<Prescription> getAllPrescriptions() {
    return prescriptionRepository.findAll();
}


    // =============================
    // CREATE NOTIFICATION
    // =============================
    private void createNotification(Long patientId, String message) {

        Notification notification = new Notification();
        notification.setPatientId(patientId);
        notification.setMessage(message);
        notification.setCreatedAt(LocalDateTime.now());

        notificationRepository.save(notification);
    }
}