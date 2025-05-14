package com.ssafy.notification.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ssafy.notification.entity.Notification;

public interface NotificationRepository extends JpaRepository<Notification, Integer> {
}
