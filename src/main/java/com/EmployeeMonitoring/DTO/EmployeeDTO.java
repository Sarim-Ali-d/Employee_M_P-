package com.EmployeeMonitoring.DTO;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class EmployeeDTO {
    private Long id;
    private String employeeId;
    private String name;
    private String email;
    private String department;
    private String position;
    private Boolean active;
    private Boolean monitoringConsent;
    private Boolean sdkInstalled;
    private LocalDateTime consentGivenAt;
    private LocalDateTime sdkInstalledAt;
    private LocalDateTime createdAt;
}