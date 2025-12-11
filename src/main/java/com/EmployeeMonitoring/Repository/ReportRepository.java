package com.EmployeeMonitoring.Repository;

import com.EmployeeMonitoring.Entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ReportRepository extends JpaRepository<ProductivityReport, Long> {
    Optional<ProductivityReport> findByEmployeeIdAndReportDate(String employeeId, LocalDate reportDate);
    List<ProductivityReport> findByEmployeeIdAndReportDateBetween(String employeeId, LocalDate start, LocalDate end);
}