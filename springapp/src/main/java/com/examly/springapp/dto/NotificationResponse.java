package com.examly.springapp.dto;

import com.examly.springapp.enums.NotificationType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NotificationResponse {
    private Long notificationId;
    private NotificationType notificationType;
    private String message;
    private boolean isRead;
    private LocalDateTime createdAt;
}
