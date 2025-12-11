package com.EmployeeMonitoring.DTO;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ActivityDTO {
    private Long id;
    private String employeeId;
    private String activityType;
    private String applicationName;
    private String windowTitle;
    private String details;
    private String url;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Long durationSeconds;
    private Boolean isProductive;
    private LocalDateTime createdAt;
}