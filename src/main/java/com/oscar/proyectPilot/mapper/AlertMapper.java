package com.oscar.proyectPilot.mapper;

import com.oscar.proyectPilot.dtoRequest.CreateAlertRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateAlertRequest;
import com.oscar.proyectPilot.dtoResponse.AlertResponse;
import com.oscar.proyectPilot.entity.Alert;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AlertMapper {

    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "userName",
            expression = "java(alert.getUser().getFirstName() + \" \" + alert.getUser().getLastName())")
    AlertResponse toResponse(Alert alert);

    List<AlertResponse> toResponseList(List<Alert> alerts);

    @Mapping(target = "user", ignore = true)
    Alert toEntity(CreateAlertRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "user", ignore = true)
    void updateEntity(UpdateAlertRequest request, @MappingTarget Alert alert);

}