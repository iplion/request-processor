package com.iplion.requestprocessor.notification.handler;

import com.iplion.requestprocessor.config.KafkaTopics;
import com.iplion.requestprocessor.model.NotificationType;
import com.iplion.requestprocessor.model.request.CreateNotificationRequest;
import com.iplion.requestprocessor.repository.NotificationOutboxRepository;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class PushHandler extends AbstractNotificationHandler {

    public PushHandler(NotificationOutboxRepository repository, KafkaTopics topics) {
        super(repository, topics);
    }

    @Override
    public NotificationType getType() {
        return NotificationType.PUSH;
    }

    @Override
    public UUID handle(CreateNotificationRequest request) {
        return saveToOutbox(topics.getPush(), request);
    }
}
