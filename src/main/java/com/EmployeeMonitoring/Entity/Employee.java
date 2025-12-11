package com.EmployeeMonitoring.Entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "employees")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, nullable = false)
    private String employeeId;
    
    private String name;
    private String email;
    private String department;
    private String position;
    
    @Column(name = "is_active")
    private boolean active = true;
    
    @Column(name = "monitoring_consent")
    private boolean monitoringConsent = false;
    
    @Column(name = "sdk_installed")
    private boolean sdkInstalled = false;
    
    private LocalDateTime consentGivenAt;
    private LocalDateTime sdkInstalledAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}