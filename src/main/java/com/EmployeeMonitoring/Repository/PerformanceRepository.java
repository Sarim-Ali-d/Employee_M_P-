package com.EmployeeMonitoring.Repository;

import com.EmployeeMonitoring.Entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PerformanceRepository extends JpaRepository<PerformanceMetric, Long> {
    List<PerformanceMetric> findByEmployeeIdAndRecordedAtBetween(String employeeId, LocalDateTime start, LocalDateTime end);
}