package com.EmployeeMonitoring.Repository;

import com.EmployeeMonitoring.Entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface SessionRepository extends JpaRepository<WorkSession, Long> {
    List<WorkSession> findByEmployeeIdAndStartTimeBetween(String employeeId, LocalDateTime start, LocalDateTime end);
    Optional<WorkSession> findByEmployeeIdAndStatus(String employeeId, String status);
}