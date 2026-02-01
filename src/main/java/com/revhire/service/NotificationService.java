package com.revhire.service;

import com.revhire.model.Notification;
import com.revhire.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;

    public List<Notification> getUnreadNotifications(int userId) {
        // Calls the specific method in your repository
        return notificationRepository.findByUserIdAndIsReadFalseOrderByCreatedAtDesc(userId);
    }

    @Transactional
    public boolean markAsRead(int notificationId) {
        return notificationRepository.findById(notificationId)
                .map(n -> {
                    n.setRead(true);
                    notificationRepository.save(n);
                    return true;
                }).orElse(false);
    }
}