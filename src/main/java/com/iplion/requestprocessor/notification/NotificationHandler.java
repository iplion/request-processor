package com.iplion.requestprocessor.notification;

import com.iplion.requestprocessor.model.NotificationType;
import com.iplion.requestprocessor.model.request.CreateNotificationRequest;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public interface NotificationHandler {
    NotificationType getType();

    UUID handle(CreateNotificationRequest request);
}
