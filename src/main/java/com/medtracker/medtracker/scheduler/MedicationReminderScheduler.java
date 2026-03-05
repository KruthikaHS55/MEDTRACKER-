package com.medtracker.medtracker.scheduler;

import com.medtracker.medtracker.model.Medication;
import com.medtracker.medtracker.model.Notification;
import com.medtracker.medtracker.repository.MedicationRepository;
import com.medtracker.medtracker.repository.NotificationRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Component
public class MedicationReminderScheduler {

    @Autowired
    private MedicationRepository medicationRepository;

    @Autowired
    private NotificationRepository notificationRepository;

    // Runs every minute
    @Scheduled(fixedRate = 60000)
    public void checkMedicationReminders(){

        LocalTime now = LocalTime.now().withSecond(0).withNano(0);

        List<Medication> medications = medicationRepository.findAll();

        for(Medication med : medications){

            if(med.getReminderTime() == null) continue;

            LocalTime medTime = med.getReminderTime().withSecond(0).withNano(0);

            if(now.equals(medTime)){

                Notification notification = new Notification();

                notification.setPatientId(med.getPatientId());
                notification.setMedicationId(med.getId());
                notification.setMessage("Reminder: Time to take " + med.getMedicineName());
                notification.setCreatedAt(LocalDateTime.now());

                notificationRepository.save(notification);
            }
        }
    }
}