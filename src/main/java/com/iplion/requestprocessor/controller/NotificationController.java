package com.iplion.requestprocessor.controller;

import com.iplion.requestprocessor.model.request.CreateNotificationRequest;
import com.iplion.requestprocessor.model.response.CreateNotificationResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import static com.iplion.requestprocessor.constant.ApiConstant.NOTIFICATION_URL;

@RequestMapping(NOTIFICATION_URL)
@Tag(name = "Notification controller", description = "Управление уведомлениями")
public interface NotificationController {
    @PostMapping
    @Operation(summary = "Создание нового уведомления")
    ResponseEntity<CreateNotificationResponse> createNotification(CreateNotificationRequest notificationRequest);
}
