package com.oscar.proyectPilot.mapper;

import com.oscar.proyectPilot.dtoRequest.CreateRequirementRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateRequirementRequest;
import com.oscar.proyectPilot.dtoResponse.RequirementResponse;
import com.oscar.proyectPilot.entity.Requirement;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RequirementMapper {

    @Mapping(target = "proyectId", source = "proyect.id")
    @Mapping(target = "proyectName", source = "proyect.name")
    RequirementResponse toResponse(Requirement requirement);

    List<RequirementResponse> toResponseList(List<Requirement> requirements);

    @Mapping(target = "proyect", ignore = true)
    Requirement toEntity(CreateRequirementRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "proyect", ignore = true)
    void updateEntity(UpdateRequirementRequest request, @MappingTarget Requirement requirement);

}