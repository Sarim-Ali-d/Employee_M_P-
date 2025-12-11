package com.EmployeeMonitoring.Repository;

import com.EmployeeMonitoring.Entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ActivityRepository extends JpaRepository<EmployeeActivity, Long> {
    List<EmployeeActivity> findByEmployeeIdAndStartTimeBetween(String employeeId, LocalDateTime start, LocalDateTime end);
    
    @Query("SELECT a FROM EmployeeActivity a WHERE a.employeeId = :employeeId AND a.createdAt >= :since")
    List<EmployeeActivity> findRecentActivities(@Param("employeeId") String employeeId, @Param("since") LocalDateTime since);
}