package com.oscar.proyectPilot.mapper;

import com.oscar.proyectPilot.dtoRequest.CreateTeamProyectRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateTeamProyectRequest;
import com.oscar.proyectPilot.dtoResponse.TeamProyectResponse;
import com.oscar.proyectPilot.entity.TeamProyect;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TeamProyectMapper {

    @Mapping(target = "proyectId", source = "proyect.id")
    @Mapping(target = "proyectName", source = "proyect.name")
    @Mapping(target = "userCompanyId", source = "userCompany.id")
    @Mapping(
            target = "userName",
            expression = "java(teamProyect.getUserCompany().getUser().getFirstName() + \" \" + teamProyect.getUserCompany().getUser().getLastName())"
    )
    TeamProyectResponse toResponse(TeamProyect teamProyect);

    List<TeamProyectResponse> toResponseList(List<TeamProyect> teamProyects);

    @Mapping(target = "proyect", ignore = true)
    @Mapping(target = "userCompany", ignore = true)
    TeamProyect toEntity(CreateTeamProyectRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "proyect", ignore = true)
    @Mapping(target = "userCompany", ignore = true)
    void updateEntity(UpdateTeamProyectRequest request,
                      @MappingTarget TeamProyect teamProyect);
}