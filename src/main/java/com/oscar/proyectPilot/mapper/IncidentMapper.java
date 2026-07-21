package com.oscar.proyectPilot.mapper;

import com.oscar.proyectPilot.dtoRequest.CreateIncidentRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateIncidentRequest;
import com.oscar.proyectPilot.dtoResponse.IncidentResponse;
import com.oscar.proyectPilot.entity.Incident;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IncidentMapper {

    @Mapping(target = "taskId", source = "task.id")
    @Mapping(target = "taskTitle", source = "task.title")
    IncidentResponse toResponse(Incident incident);

    List<IncidentResponse> toResponseList(List<Incident> incidents);

    @Mapping(target = "task", ignore = true)
    Incident toEntity(CreateIncidentRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "task", ignore = true)
    void updateEntity(UpdateIncidentRequest request, @MappingTarget Incident incident);

}