package com.revhire.controller;

import com.revhire.model.Notification;
import com.revhire.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import java.util.List;

/**
 * Controller for handling user notifications.
 */
@Controller
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    /**
     * Fetches unread notifications for a user.
     * Used by the UI to display alerts for applications or job updates.
     */
    public List<Notification> getNotifications(int userId) {
        if (userId <= 0) {
            throw new IllegalArgumentException("Invalid User ID");
        }
        return notificationService.getUnreadNotifications(userId);
    }

    /**
     * Marks a specific notification as read.
     */
    public boolean markAsRead(int notificationId) {
        return notificationService.markAsRead(notificationId);
    }
}