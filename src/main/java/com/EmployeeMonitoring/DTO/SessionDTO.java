package com.EmployeeMonitoring.DTO;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class SessionDTO {
    private Long id;
    private String employeeId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Long durationMinutes;
    private String sessionType;
    private String status;
    private Long keystrokeCount;
    private Long mouseClickCount;
    private Integer applicationsUsed;
    private Double productivityScore;
    private LocalDateTime createdAt;
}