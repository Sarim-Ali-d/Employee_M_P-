package com.EmployeeMonitoring.Controller;

import com.EmployeeMonitoring.DTO.*;
import com.EmployeeMonitoring.Service.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {
    
    private final EmployeeService employeeService;
    
    @PostMapping
    public ResponseEntity<EmployeeDTO> createEmployee(@RequestBody EmployeeDTO employeeDTO) {
        log.info("Creating new employee: {}", employeeDTO.getEmployeeId());
        EmployeeDTO created = employeeService.createEmployee(employeeDTO);
        return ResponseEntity.ok(created);
    }
    
    @GetMapping("/{employeeId}")
    public ResponseEntity<EmployeeDTO> getEmployee(@PathVariable String employeeId) {
        log.info("Fetching employee: {}", employeeId);
        return employeeService.getEmployee(employeeId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PutMapping("/{employeeId}/consent")
    public ResponseEntity<EmployeeDTO> updateConsent(
            @PathVariable String employeeId,
            @RequestParam boolean consent) {
        log.info("Updating consent for employee: {} to {}", employeeId, consent);
        EmployeeDTO updated = employeeService.updateEmployeeConsent(employeeId, consent);
        return ResponseEntity.ok(updated);
    }
    
    @GetMapping
    public ResponseEntity<List<EmployeeDTO>> getAllEmployees() {
        log.info("Fetching all employees");
        List<EmployeeDTO> employees = employeeService.getAllEmployees();
        return ResponseEntity.ok(employees);
    }
    
    @GetMapping("/{employeeId}/validate")
    public ResponseEntity<Map<String, Boolean>> validateEmployee(@PathVariable String employeeId) {
        log.info("Validating employee: {}", employeeId);
        boolean isValid = employeeService.validateEmployee(employeeId);
        return ResponseEntity.ok(Map.of("valid", isValid));
    }
}