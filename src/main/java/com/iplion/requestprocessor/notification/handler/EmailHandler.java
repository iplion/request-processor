package com.iplion.requestprocessor.notification.handler;

import com.iplion.requestprocessor.config.KafkaTopics;
import com.iplion.requestprocessor.model.NotificationType;
import com.iplion.requestprocessor.model.request.CreateNotificationRequest;
import com.iplion.requestprocessor.repository.NotificationOutboxRepository;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class EmailHandler extends AbstractNotificationHandler {

    public EmailHandler(NotificationOutboxRepository repository, KafkaTopics topics) {
        super(repository, topics);
    }

    @Override
    public NotificationType getType() {
        return NotificationType.EMAIL;
    }

    @Override
    public UUID handle(CreateNotificationRequest request) {
        return saveToOutbox(topics.getEmail(), request);
    }
}
