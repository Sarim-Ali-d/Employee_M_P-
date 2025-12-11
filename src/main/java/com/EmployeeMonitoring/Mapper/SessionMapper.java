package com.EmployeeMonitoring.Mapper;

import com.EmployeeMonitoring.DTO.*;
import com.EmployeeMonitoring.Entity.*;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface SessionMapper {
    SessionMapper INSTANCE = Mappers.getMapper(SessionMapper.class);
    
    SessionDTO toDTO(WorkSession session);
    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    WorkSession toEntity(SessionDTO sessionDTO);
    
    java.util.List<SessionDTO> toDTOList(java.util.List<WorkSession> sessions);
}