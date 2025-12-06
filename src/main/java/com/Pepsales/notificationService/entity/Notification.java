package com.Pepsales.notificationService.entity;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable; // Import the Serializable interface
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Notification implements Serializable { // Implement Serializable
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "notification_seq")
    @SequenceGenerator(name = "notification_seq", sequenceName = "notification_sequence", allocationSize = 1)
    private Long id;

    private Long userId;

    @Enumerated(EnumType.STRING)
    private NotificationType type;

    private String message;

    private boolean sent;

    private LocalDateTime timestamp;
}