package com.EmployeeMonitoring.DTO;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class PerformanceDTO {
    private Long id;
    private String employeeId;
    private LocalDateTime recordedAt;
    private Double cpuUsagePercent;
    private Double memoryUsagePercent;
    private Long memoryUsedMB;
    private Double diskUsagePercent;
    private Long networkBytesSent;
    private Long networkBytesReceived;
    private Integer activeProcesses;
    private Long systemUptimeMinutes;
    private LocalDateTime createdAt;
}