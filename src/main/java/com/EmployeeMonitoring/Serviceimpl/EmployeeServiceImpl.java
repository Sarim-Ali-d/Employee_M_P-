package com.EmployeeMonitoring.Serviceimpl;

import com.EmployeeMonitoring.DTO.*;
import com.EmployeeMonitoring.Entity.*;
import com.EmployeeMonitoring.Mapper.*;
import com.EmployeeMonitoring.Repository.*;
import com.EmployeeMonitoring.Service.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {
    
    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;
    
    @Override
    @Transactional
    public EmployeeDTO createEmployee(EmployeeDTO employeeDTO) {
        log.info("Creating employee: {}", employeeDTO.getEmployeeId());
        
        if (employeeRepository.existsByEmployeeId(employeeDTO.getEmployeeId())) {
            throw new RuntimeException("Employee already exists: " + employeeDTO.getEmployeeId());
        }
        
        Employee employee = employeeMapper.toEntity(employeeDTO);
        Employee saved = employeeRepository.save(employee);
        
        return employeeMapper.toDTO(saved);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<EmployeeDTO> getEmployee(String employeeId) {
        return employeeRepository.findByEmployeeId(employeeId)
                .map(employeeMapper::toDTO);
    }
    
    @Override
    @Transactional
    public EmployeeDTO updateEmployeeConsent(String employeeId, boolean consent) {
        log.info("Updating consent for employee: {} to {}", employeeId, consent);
        
        Employee employee = employeeRepository.findByEmployeeId(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found: " + employeeId));
        
        employee.setMonitoringConsent(consent);
        if (consent) {
            employee.setConsentGivenAt(LocalDateTime.now());
        }
        
        Employee updated = employeeRepository.save(employee);
        return employeeMapper.toDTO(updated);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<EmployeeDTO> getAllEmployees() {
        return employeeRepository.findAll()
                .stream()
                .map(employeeMapper::toDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public boolean validateEmployee(String employeeId) {
        return employeeRepository.findByEmployeeId(employeeId)
                .map(Employee::isMonitoringConsent)
                .orElse(false);
    }
}