package com.example.ms_notification.dto;


import lombok.Data;

@Data
public class BirthdayEvent {
    private Long teacherId;
    private String teacherName;
    private String email;
    private String message;
}