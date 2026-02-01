package com.revhire.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.sql.Timestamp;
import org.hibernate.annotations.CreationTimestamp;

/**
 * Entity class representing a system notification.
 * Mapped to the 'notifications' table in the RevHire database.
 */
@Entity
@Table(name = "notifications")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "notification_id")
    private int notificationId;

    @Column(name = "user_id", nullable = false)
    private int userId;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String message;

    @Column(name = "is_read")
    private boolean isRead = false;

    /**
     * Automatically sets the timestamp when the notification is created.
     */
    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private Timestamp createdAt;

    /**
     * Constructor used by your current DAO logic for fetching notifications.
     */
    public Notification(int notificationId, String message, Timestamp createdAt) {
        this.notificationId = notificationId;
        this.message = message;
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "[" + createdAt + "] " + message + (isRead ? " (Read)" : " (Unread)");
    }
}