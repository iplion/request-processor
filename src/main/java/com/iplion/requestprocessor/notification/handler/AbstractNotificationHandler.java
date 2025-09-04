package com.iplion.requestprocessor.notification.handler;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.iplion.requestprocessor.config.KafkaTopics;
import com.iplion.requestprocessor.model.entity.OutboxMessage;
import com.iplion.requestprocessor.model.request.CreateNotificationRequest;
import com.iplion.requestprocessor.notification.NotificationHandler;
import com.iplion.requestprocessor.repository.NotificationOutboxRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

import java.util.UUID;

@Log4j2
@RequiredArgsConstructor
public abstract class AbstractNotificationHandler implements NotificationHandler {

    private final ObjectMapper mapper = new ObjectMapper();
    protected final NotificationOutboxRepository repository;
    protected final KafkaTopics topics;

    public UUID saveToOutbox(String topic, CreateNotificationRequest request) {
        UUID key = UUID.randomUUID();

        try {
            String payload = mapper.writeValueAsString(request);
            OutboxMessage outboxMessage = new OutboxMessage(key.toString(), payload, topic);
            repository.save(outboxMessage);

            log.info("Подготовлено сообщение для отправки. Key: {}, Payload: {}, topic: {}",
                key, payload, topic);

        } catch (Exception e) {
            log.error("Ошибка при подготовке сообщения", e);

            throw new RuntimeException(e);
        }

        return key;
    }
}
