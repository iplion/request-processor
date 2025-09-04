package com.iplion.requestprocessor.notification;

import com.iplion.requestprocessor.model.NotificationType;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class NotificationHandlerFactory {

    private final Map<NotificationType, NotificationHandler> handlers;

    public NotificationHandlerFactory(List<NotificationHandler> handlersList) {
        this.handlers = handlersList.stream()
            .collect(Collectors.toMap(NotificationHandler::getType, h -> h));
    }

    public NotificationHandler getHandler(NotificationType type) {
        return handlers.get(type);
    }
}
