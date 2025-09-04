package com.iplion.requestprocessor.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "outbox")
@Data
public class OutboxSchedulerProperties {
    private int batchSize;
    private long delayMs;
}
