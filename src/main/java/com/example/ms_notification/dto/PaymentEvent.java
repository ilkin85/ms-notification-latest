package com.example.ms_notification.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class PaymentEvent {
    private Long studentId;
    private String studentName;
    private String email;
    private BigDecimal amount;
    private String status;
}