package com.example.ms_notification.service;


import com.example.ms_notification.entity.Notification;
import com.example.ms_notification.entity.NotificationStatus;
import com.example.ms_notification.entity.NotificationType;
import com.example.ms_notification.entity.RecordStatus;
import com.example.ms_notification.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class MailService {
    private final JavaMailSender mailSender;
    private final NotificationRepository notificationRepository;

    @Transactional
    public void sendAndStore(NotificationType type, String to, String subject, String body) {

        Notification n = new Notification();
        n.setType(type);
        n.setToEmail(to);
        n.setSubject(subject);
        n.setBody(body);
        n.setCreatedAt(LocalDateTime.now());
        n.setRecordStatus(RecordStatus.ACTIVE);

        try {
            SimpleMailMessage msg = new SimpleMailMessage();
            msg.setTo(to);
            msg.setSubject(subject);
            msg.setText(body);

            mailSender.send(msg);

            n.setStatus(NotificationStatus.SENT);
        } catch (Exception e) {
            n.setStatus(NotificationStatus.FAILED);
        }

        notificationRepository.save(n);
    }
}
