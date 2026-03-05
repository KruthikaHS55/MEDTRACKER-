package com.medtracker.medtracker.controller;

import com.medtracker.medtracker.model.Notification;
import com.medtracker.medtracker.repository.NotificationRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@CrossOrigin("*")
public class NotificationController {

    @Autowired
    private NotificationRepository notificationRepository;

    // =============================
    // GET NOTIFICATIONS
    // =============================
    @GetMapping("/{patientId}")
    public List<Notification> getNotifications(@PathVariable Long patientId) {
        return notificationRepository.findByPatientIdOrderByCreatedAtDesc(patientId);
    }

    // =============================
    // MARK MEDICATION AS TAKEN
    // =============================
    @PostMapping("/taken/{id}")
    public Notification markAsTaken(@PathVariable Long id){

        Notification n = notificationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found"));

        n.setTaken(true);
        n.setIsRead(true);

        return notificationRepository.save(n);
    }

    // =============================
    // SNOOZE REMINDER
    // =============================
    @PostMapping("/snooze/{id}")
    public Notification snoozeReminder(@PathVariable Long id){

        Notification n = notificationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found"));

        n.setSnoozeUntil(LocalDateTime.now().plusMinutes(10));

        return notificationRepository.save(n);
    }
}