// src/main/java/com/example/visitor/model/Visitor.java
package com.example.VisitorMangment4.model;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "visitors")
public class Visitor {
    @Id
    private String id;
    private String name;
    private String email;
    private String phone;
    private String purpose;
    private String notifyEmail; // New field for notification email
    private String status; // PENDING, APPROVED, DENIED
    private LocalDateTime checkInTime;
    private LocalDateTime checkOutTime;

    // Constructors
    public Visitor() {}

    public Visitor(String name, String email, String phone, String purpose, String notifyEmail, LocalDateTime checkInTime) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.purpose = purpose;
        this.notifyEmail = notifyEmail;
        this.checkInTime = checkInTime;
        this.status = "PENDING";
    }



    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getPurpose() { return purpose; }
    public void setPurpose(String purpose) { this.purpose = purpose; }
    public String getNotifyEmail() { return notifyEmail; }
    public void setNotifyEmail(String notifyEmail) { this.notifyEmail = notifyEmail; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getCheckInTime() { return checkInTime; }
    public void setCheckInTime(LocalDateTime checkInTime) { this.checkInTime = checkInTime; }
    public LocalDateTime getCheckOutTime() { return checkOutTime; }
    public void setCheckOutTime(LocalDateTime checkOutTime) { this.checkOutTime = checkOutTime; }
}