package com.EmployeeMonitoring.Mapper;

import com.EmployeeMonitoring.DTO.*;
import com.EmployeeMonitoring.Entity.*;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface PerformanceMapper {
    PerformanceMapper INSTANCE = Mappers.getMapper(PerformanceMapper.class);
    
    PerformanceDTO toDTO(PerformanceMetric metric);
    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    PerformanceMetric toEntity(PerformanceDTO performanceDTO);
    
    java.util.List<PerformanceDTO> toDTOList(java.util.List<PerformanceMetric> metrics);
}