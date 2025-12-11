package com.EmployeeMonitoring.Mapper;

import com.EmployeeMonitoring.DTO.*;
import com.EmployeeMonitoring.Entity.*;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ScreenCaptureMapper {
    ScreenCaptureMapper INSTANCE = Mappers.getMapper(ScreenCaptureMapper.class);
    
    ScreenCaptureDTO toDTO(ScreenCapture screenCapture);
    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    ScreenCapture toEntity(ScreenCaptureDTO screenCaptureDTO);
    
    java.util.List<ScreenCaptureDTO> toDTOList(java.util.List<ScreenCapture> captures);
}