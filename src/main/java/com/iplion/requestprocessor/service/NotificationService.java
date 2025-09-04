package com.iplion.requestprocessor.service;

import com.iplion.requestprocessor.model.request.CreateNotificationRequest;
import com.iplion.requestprocessor.model.response.CreateNotificationResponse;
import com.iplion.requestprocessor.notification.NotificationHandlerFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationHandlerFactory factory;

    public CreateNotificationResponse createNotification(CreateNotificationRequest notification) {
        return new CreateNotificationResponse(
            "Уведомление создано успешно. ID: " +
                factory.getHandler(notification.getType()).handle(notification)
        );
    }
}
