package com.examly.springapp.service;

import com.examly.springapp.dto.*;

import java.util.List;

public interface NotificationService {

    ApiResponse sendNotification(NotificationRequest request);

    List<NotificationResponse> getAllNotifications();

    List<NotificationResponse> getNotificationsForUser(String email);
}
