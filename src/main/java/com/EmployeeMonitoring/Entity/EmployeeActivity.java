package com.EmployeeMonitoring.Entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "employee_activities")
public class EmployeeActivity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "employee_id", nullable = false)
    private String employeeId;
    
    @Column(name = "activity_type", nullable = false)
    private String activityType; // APP_USAGE, KEYSTROKE, MOUSE, BROWSER
    
    @Column(name = "application_name")
    private String applicationName;
    
    @Column(name = "window_title")
    private String windowTitle;
    
    private String details;
    private String url;
    
    @Column(name = "start_time", nullable = false)
    private LocalDateTime startTime;
    
    @Column(name = "end_time")
    private LocalDateTime endTime;
    
    @Column(name = "duration_seconds")
    private Long durationSeconds;
    
    @Column(name = "is_productive")
    private Boolean isProductive;
    
    private LocalDateTime createdAt;
    
    @PrePersist
    protected void onCreate() {
        if (startTime == null) {
            startTime = LocalDateTime.now();
        }
        createdAt = LocalDateTime.now();
        
        // Auto-calculate duration if end time is provided
        if (startTime != null && endTime != null && durationSeconds == null) {
            durationSeconds = java.time.Duration.between(startTime, endTime).getSeconds();
        }
    }
}