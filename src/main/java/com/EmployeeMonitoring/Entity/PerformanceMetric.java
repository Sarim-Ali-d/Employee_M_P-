package com.EmployeeMonitoring.Entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "performance_metrics")
public class PerformanceMetric {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "employee_id", nullable = false)
    private String employeeId;
    
    @Column(name = "recorded_at", nullable = false)
    private LocalDateTime recordedAt;
    
    // CPU Metrics
    @Column(name = "cpu_usage_percent")
    private Double cpuUsagePercent;
    
    // Memory Metrics
    @Column(name = "memory_usage_percent")
    private Double memoryUsagePercent;
    
    @Column(name = "memory_used_mb")
    private Long memoryUsedMB;
    
    // Disk Metrics
    @Column(name = "disk_usage_percent")
    private Double diskUsagePercent;
    
    // Network Metrics
    @Column(name = "network_bytes_sent")
    private Long networkBytesSent;
    
    @Column(name = "network_bytes_received")
    private Long networkBytesReceived;
    
    // System Metrics
    @Column(name = "active_processes")
    private Integer activeProcesses;
    
    @Column(name = "system_uptime_minutes")
    private Long systemUptimeMinutes;
    
    private LocalDateTime createdAt;
    
    @PrePersist
    protected void onCreate() {
        if (recordedAt == null) {
            recordedAt = LocalDateTime.now();
        }
        createdAt = LocalDateTime.now();
    }
}