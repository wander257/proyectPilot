package com.oscar.proyectPilot.mapper;

import com.oscar.proyectPilot.dtoRequest.CreateProyectRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateProyectRequest;
import com.oscar.proyectPilot.dtoResponse.ProyectResponse;
import com.oscar.proyectPilot.entity.Proyect;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProyectMapper {

    @Mapping(target = "companyId", source = "company.id")
    @Mapping(target = "companyName", source = "company.name")
    @Mapping(target = "clientId", source = "client.id")
    @Mapping(target = "clientName", source = "client.name")
    @Mapping(target = "contractId", source = "contract.id")
    @Mapping(target = "contractTitle", source = "contract.title")
    ProyectResponse toResponse(Proyect proyect);

    List<ProyectResponse> toResponseList(List<Proyect> proyects);

    @Mapping(target = "company", ignore = true)
    @Mapping(target = "client", ignore = true)
    @Mapping(target = "contract", ignore = true)
    Proyect toEntity(CreateProyectRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "company", ignore = true)
    @Mapping(target = "client", ignore = true)
    @Mapping(target = "contract", ignore = true)
    void updateEntity(UpdateProyectRequest request, @MappingTarget Proyect proyect);

}