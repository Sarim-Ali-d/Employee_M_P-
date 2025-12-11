package com.EmployeeMonitoring.DTO;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ScreenCaptureDTO {
    private Long id;
    private String employeeId;
    private LocalDateTime capturedAt;
    private String imagePath;
    private String thumbnailPath;
    private String imageFormat;
    private Long fileSizeBytes;
    private String applicationName;
    private String windowTitle;
    private Boolean blurred;
    private String privacyLevel;
    private String captureReason;
    private LocalDateTime createdAt;
}