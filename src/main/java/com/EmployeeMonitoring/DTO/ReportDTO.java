package com.EmployeeMonitoring.DTO;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class ReportDTO {
    private Long id;
    private String employeeId;
    private LocalDate reportDate;
    private Integer totalActiveMinutes;
    private Integer productiveMinutes;
    private Integer neutralMinutes;
    private Integer unproductiveMinutes;
    private Double productivityScore;
    private Integer applicationsUsed;
    private Long keystrokesTotal;
    private Long mouseClicksTotal;
    private Integer sessionsCompleted;
    private String peakProductivityHour;
    private String summary;
    private String improvementSuggestions;
    private LocalDateTime createdAt;
}