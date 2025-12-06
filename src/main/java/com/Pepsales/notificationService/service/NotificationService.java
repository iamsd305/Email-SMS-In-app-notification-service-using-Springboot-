package com.Pepsales.notificationService.service;

import com.Pepsales.notificationService.dto.NotificationRequest;
import com.Pepsales.notificationService.entity.Notification;
import com.Pepsales.notificationService.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationService {
    private final NotificationRepository repository;
    private final RabbitTemplate rabbitTemplate;



    public Notification sendNotification(NotificationRequest request) {
        Notification notification = Notification.builder()
                .userId(request.getUserId())
                .type(request.getType())
                .message(request.getMessage())
                .sent(false)
                .timestamp(LocalDateTime.now())
                .build();

        Notification saved = repository.save(notification);
        rabbitTemplate.convertAndSend("notificationQueue", saved);
        return saved;
    }

    public List<Notification> getNotificationsForUser(Long userId) {
        return repository.findByUserId(userId);
    }
}
