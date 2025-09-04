package com.iplion.requestprocessor.model.request;

import com.iplion.requestprocessor.model.NotificationType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateNotificationRequest {
    @NotNull(message = "Тип сообщения обязателен")
    private NotificationType type;

    @NotBlank(message = "Сообщение не может быть пустым")
    private String message;
}
