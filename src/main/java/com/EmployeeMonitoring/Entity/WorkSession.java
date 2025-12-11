package com.EmployeeMonitoring.Entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "work_sessions")
public class WorkSession {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "employee_id", nullable = false)
    private String employeeId;
    
    @Column(name = "start_time", nullable = false)
    private LocalDateTime startTime;
    
    @Column(name = "end_time")
    private LocalDateTime endTime;
    
    @Column(name = "duration_minutes")
    private Long durationMinutes;
    
    @Column(name = "session_type", nullable = false)
    private String sessionType; // AUTOMATIC, MANUAL
    
    @Column(nullable = false)
    private String status; // ACTIVE, COMPLETED, PAUSED
    
    @Column(name = "keystroke_count")
    private Long keystrokeCount = 0L;
    
    @Column(name = "mouse_click_count")
    private Long mouseClickCount = 0L;
    
    @Column(name = "applications_used")
    private Integer applicationsUsed = 0;
    
    @Column(name = "productivity_score")
    private Double productivityScore;
    
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    @PrePersist
    protected void onCreate() {
        if (startTime == null) {
            startTime = LocalDateTime.now();
        }
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
        
        // Calculate duration if session ended
        if (endTime != null && startTime != null && durationMinutes == null) {
            durationMinutes = java.time.Duration.between(startTime, endTime).toMinutes();
        }
    }
}