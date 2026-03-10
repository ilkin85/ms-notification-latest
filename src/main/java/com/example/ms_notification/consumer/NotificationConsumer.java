package com.example.ms_notification.consumer;

import com.example.ms_notification.config.RabbitConfig;
import com.example.ms_notification.dto.BirthdayEvent;
import com.example.ms_notification.dto.PaymentEvent;
import com.example.ms_notification.entity.NotificationType;
import com.example.ms_notification.service.MailService;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class NotificationConsumer {

    private final MailService mailService;

    @RabbitListener(queues = RabbitConfig.BIRTHDAY_QUEUE)
    public void handleBirthday(BirthdayEvent event) {
        mailService.sendAndStore(NotificationType.BIRTHDAY,
                event.getEmail(),
                "Happy Birthday, " + event.getTeacherName(),
                event.getMessage());
    }

    @RabbitListener(queues = RabbitConfig.PAYMENTS_QUEUE)
    public void handlePayment(PaymentEvent event) {
        mailService.sendAndStore(NotificationType.PAYMENT,
                event.getEmail(),
                "Payment " + event.getStatus() + " for " + event.getStudentName(),
                "Dear " + event.getStudentName() + ", your payment is " + event.getStatus());
    }

    @RabbitListener(queues = RabbitConfig.PAYMENTS_DLQ)
    public void handlePaymentDLQ(Object event) {
        mailService.sendAndStore(NotificationType.DLQ_ALERT,
                "admin@company.com",
                "DLQ ALERT",
                "Payment event moved to DLQ: " + event.toString());
    }

    @RabbitListener(queues = RabbitConfig.BIRTHDAY_DLQ)
    public void handleBirthdayDLQ(Object event) {
        mailService.sendAndStore(NotificationType.DLQ_ALERT,
                "admin@company.com",
                "DLQ ALERT",
                "Birthday event moved to DLQ: " + event.toString());
    }
}