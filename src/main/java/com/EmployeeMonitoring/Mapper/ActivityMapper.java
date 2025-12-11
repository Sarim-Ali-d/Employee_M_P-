package com.EmployeeMonitoring.Mapper;

import com.EmployeeMonitoring.DTO.*;
import com.EmployeeMonitoring.Entity.*;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ActivityMapper {
    ActivityMapper INSTANCE = Mappers.getMapper(ActivityMapper.class);
    
    ActivityDTO toDTO(EmployeeActivity activity);
    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    EmployeeActivity toEntity(ActivityDTO activityDTO);
    
    java.util.List<ActivityDTO> toDTOList(java.util.List<EmployeeActivity> activities);
}