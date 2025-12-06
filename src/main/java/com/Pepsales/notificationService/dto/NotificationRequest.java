package com.Pepsales.notificationService.dto;

import com.Pepsales.notificationService.entity.NotificationType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class NotificationRequest {
    @NotNull
    private Long userId;

    @NotNull
    private NotificationType type;

    @NotBlank
    private String message;
}
