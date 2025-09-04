package com.iplion.requestprocessor.service;

import com.iplion.requestprocessor.config.OutboxSchedulerProperties;
import com.iplion.requestprocessor.model.entity.OutboxMessage;
import com.iplion.requestprocessor.repository.NotificationOutboxRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Log4j2
public class OutboxSchedulerService {

    private final NotificationOutboxRepository repository;
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final OutboxSchedulerProperties properties;

    @Scheduled(fixedDelayString = "${outbox.delay-ms}")
    public void processOutbox() {
        List<OutboxMessage> messages =
            repository.findAllBySentFalse(PageRequest.of(
                0,
                properties.getBatchSize(),
                Sort.by("createdAt").ascending())
            );

        for (OutboxMessage msg : messages) {
            try {
                kafkaTemplate.send(msg.getTopic(), msg.getKey(), msg.getValue()).get();
                msg.setSent(true);
                log.info("Сообщение отправлено. key={}, topic={}", msg.getKey(), msg.getTopic());
            } catch (Exception e) {
                msg.setAttempt(msg.getAttempt() + 1);
                log.error("Ошибка при отправке. key={}, attempt={}", msg.getKey(), msg.getAttempt(), e);
            }

            repository.save(msg);
        }
    }
}