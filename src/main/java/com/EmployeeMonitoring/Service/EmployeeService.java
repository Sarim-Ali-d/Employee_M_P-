package com.EmployeeMonitoring.Service;

import com.EmployeeMonitoring.DTO.*;
import java.util.List;
import java.util.Optional;

public interface EmployeeService {
    EmployeeDTO createEmployee(EmployeeDTO employeeDTO);
    Optional<EmployeeDTO> getEmployee(String employeeId);
    EmployeeDTO updateEmployeeConsent(String employeeId, boolean consent);
    List<EmployeeDTO> getAllEmployees();
    boolean validateEmployee(String employeeId);
}