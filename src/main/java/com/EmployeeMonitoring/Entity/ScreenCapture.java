package com.EmployeeMonitoring.Entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "screen_captures")
public class ScreenCapture {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "employee_id", nullable = false)
    private String employeeId;
    
    @Column(name = "captured_at", nullable = false)
    private LocalDateTime capturedAt;
    
    @Column(name = "image_path")
    private String imagePath; // Store file path instead of BLOB for efficiency
    
    @Column(name = "thumbnail_path")
    private String thumbnailPath;
    
    @Column(name = "image_format")
    private String imageFormat = "PNG";
    
    @Column(name = "file_size_bytes")
    private Long fileSizeBytes;
    
    @Column(name = "application_name")
    private String applicationName;
    
    @Column(name = "window_title")
    private String windowTitle;
    
    @Column(name = "is_blurred")
    private boolean blurred = true;
    
    @Column(name = "privacy_level")
    private String privacyLevel; // LOW, MEDIUM, HIGH
    
    @Column(name = "capture_reason")
    private String captureReason; // AUTOMATIC, MANUAL, ACTIVITY_BASED
    
    private LocalDateTime createdAt;
    
    @PrePersist
    protected void onCreate() {
        if (capturedAt == null) {
            capturedAt = LocalDateTime.now();
        }
        createdAt = LocalDateTime.now();
    }
}