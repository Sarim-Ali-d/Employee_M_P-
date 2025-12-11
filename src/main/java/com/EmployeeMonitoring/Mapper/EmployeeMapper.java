package com.EmployeeMonitoring.Mapper;

import com.EmployeeMonitoring.DTO.*;
import com.EmployeeMonitoring.Entity.*;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {
    EmployeeMapper INSTANCE = Mappers.getMapper(EmployeeMapper.class);
    
    EmployeeDTO toDTO(Employee employee);
    
    Employee toEntity(EmployeeDTO employeeDTO);
    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromDTO(EmployeeDTO employeeDTO, @org.mapstruct.MappingTarget Employee employee);
}