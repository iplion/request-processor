package com.iplion.requestprocessor.notification.handler;

import com.iplion.requestprocessor.config.KafkaTopics;
import com.iplion.requestprocessor.model.NotificationType;
import com.iplion.requestprocessor.model.request.CreateNotificationRequest;
import com.iplion.requestprocessor.repository.NotificationOutboxRepository;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class TelegramHandler extends AbstractNotificationHandler {

    public TelegramHandler(NotificationOutboxRepository repository, KafkaTopics topics) {
        super(repository, topics);
    }

    @Override
    public NotificationType getType() {
        return NotificationType.TG_MESSAGE;
    }

    @Override
    public UUID handle(CreateNotificationRequest request) {
        return saveToOutbox(topics.getTelegram(), request);
    }
}
