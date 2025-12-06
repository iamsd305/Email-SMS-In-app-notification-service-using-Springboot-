package com.Pepsales.notificationService.controller;

import com.Pepsales.notificationService.dto.NotificationRequest;
import com.Pepsales.notificationService.entity.Notification;
import com.Pepsales.notificationService.service.NotificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class NotificationController {
    private final NotificationService service;

    @PostMapping("/notifications")
    public ResponseEntity<Notification> sendNotification(@Valid @RequestBody NotificationRequest request) {
        return ResponseEntity.ok(service.sendNotification(request));
    }

    @GetMapping("/users/{id}/notifications")
    public ResponseEntity<List<Notification>> getUserNotifications(@PathVariable Long id) {
        return ResponseEntity.ok(service.getNotificationsForUser(id));
    }
}
