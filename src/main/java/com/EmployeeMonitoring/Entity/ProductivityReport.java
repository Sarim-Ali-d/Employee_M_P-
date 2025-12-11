package com.EmployeeMonitoring.Entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "productivity_reports")
public class ProductivityReport {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "employee_id", nullable = false)
    private String employeeId;
    
    @Column(name = "report_date", nullable = false)
    private LocalDate reportDate;
    
    @Column(name = "total_active_minutes")
    private Integer totalActiveMinutes;
    
    @Column(name = "productive_minutes")
    private Integer productiveMinutes;
    
    @Column(name = "neutral_minutes")
    private Integer neutralMinutes;
    
    @Column(name = "unproductive_minutes")
    private Integer unproductiveMinutes;
    
    @Column(name = "productivity_score")
    private Double productivityScore;
    
    @Column(name = "applications_used")
    private Integer applicationsUsed;
    
    @Column(name = "keystrokes_total")
    private Long keystrokesTotal;
    
    @Column(name = "mouse_clicks_total")
    private Long mouseClicksTotal;
    
    @Column(name = "sessions_completed")
    private Integer sessionsCompleted;
    
    @Column(name = "peak_productivity_hour")
    private String peakProductivityHour;
    
    @Lob
    private String summary;
    
    @Lob
    @Column(name = "improvement_suggestions")
    private String improvementSuggestions;
    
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