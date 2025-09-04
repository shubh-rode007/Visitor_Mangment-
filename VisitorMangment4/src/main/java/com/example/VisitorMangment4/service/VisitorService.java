package com.example.VisitorMangment4.service;

import com.example.VisitorMangment4.model.Visitor;
import com.example.VisitorMangment4.repository.VisitorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;

@Service
public class VisitorService {
    private static final Logger log = LoggerFactory.getLogger(VisitorService.class);
    @Autowired
    private VisitorRepository visitorRepository;
    @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.username:}")
    private String mailFromAddress;

    @Value("${app.base-url:http://localhost:8080}")
    private String appBaseUrl;

    public Visitor registerVisitor(Visitor visitor) {
        visitor.setCheckInTime(LocalDateTime.now());
        if (visitor.getStatus() == null || visitor.getStatus().isBlank()) {
            visitor.setStatus("PENDING");
        }
        Visitor savedVisitor = visitorRepository.save(visitor);
        if (visitor.getNotifyEmail() != null && !visitor.getNotifyEmail().isEmpty()) {
            sendNotificationEmail(visitor);
        }
        return savedVisitor;
    }

    private void sendNotificationEmail(Visitor visitor) {
        try {
            log.info("Attempting to send visitor notification to {}", visitor.getNotifyEmail());
            SimpleMailMessage message = new SimpleMailMessage();
            if (mailFromAddress != null && !mailFromAddress.isBlank()) {
                message.setFrom(mailFromAddress);
            }
            message.setTo(visitor.getNotifyEmail());
            message.setSubject("Visitor Approval Request");
            String approveUrl = appBaseUrl + "/visitors/approve/" + visitor.getId();
            String denyUrl = appBaseUrl + "/visitors/deny/" + visitor.getId();
            message.setText("A new visitor is awaiting your approval:\n\n" +
                    "Name: " + visitor.getName() + "\n" +
                    "Email: " + visitor.getEmail() + "\n" +
                    "Phone: " + visitor.getPhone() + "\n" +
                    "Purpose: " + visitor.getPurpose() + "\n" +
                    "Check-In Time: " + visitor.getCheckInTime() + "\n\n" +
                    "Approve: " + approveUrl + "\n" +
                    "Deny: " + denyUrl + "\n");
            mailSender.send(message);
            log.info("Notification email queued successfully to {}", visitor.getNotifyEmail());
        } catch (Exception ex) {
            // Log and continue without failing the request
            log.warn("Failed to send notification email to {}: {}", visitor.getNotifyEmail(), ex.getMessage());
        }
    }

    public java.util.List<Visitor> getAllVisitors() {
        return visitorRepository.findAll();
    }

    public void updateStatus(String id, String newStatus) {
        visitorRepository.findById(id).ifPresent(visitor -> {
            visitor.setStatus(newStatus);
            visitorRepository.save(visitor);
        });
    }

    public void checkOutVisitor(String id) {
        visitorRepository.findById(id).ifPresent(visitor -> {
            visitor.setCheckOutTime(LocalDateTime.now());
            visitorRepository.save(visitor);
        });
    }

    public void deleteVisitor(String id) {
        if (id == null || id.isBlank()) {
            return;
        }
        visitorRepository.deleteById(id);
    }
    // ... other methods ...
}