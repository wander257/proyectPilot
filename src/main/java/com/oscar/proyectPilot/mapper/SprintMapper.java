package com.oscar.proyectPilot.mapper;

import com.oscar.proyectPilot.dtoRequest.CreateSprintRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateSprintRequest;
import com.oscar.proyectPilot.dtoResponse.SprintResponse;
import com.oscar.proyectPilot.entity.Sprint;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SprintMapper {

    @Mapping(target = "proyectId", source = "proyect.id")
    @Mapping(target = "proyectName", source = "proyect.name")
    SprintResponse toResponse(Sprint sprint);

    List<SprintResponse> toResponseList(List<Sprint> sprints);

    @Mapping(target = "proyect", ignore = true)
    Sprint toEntity(CreateSprintRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "proyect", ignore = true)
    void updateEntity(UpdateSprintRequest request, @MappingTarget Sprint sprint);

}