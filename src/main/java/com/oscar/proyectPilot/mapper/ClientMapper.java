package com.oscar.proyectPilot.mapper;

import com.oscar.proyectPilot.dtoRequest.CreateClientRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateClientRequest;
import com.oscar.proyectPilot.dtoResponse.ClientResponse;
import com.oscar.proyectPilot.entity.Client;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    @Mapping(target = "companyId", source = "company.id")
    @Mapping(target = "companyName", source = "company.name")
    ClientResponse toResponse(Client client);

    List<ClientResponse> toResponseList(List<Client> clients);

    @Mapping(target = "company", ignore = true)
    Client toEntity(CreateClientRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "company", ignore = true)
    void updateEntity(UpdateClientRequest request, @MappingTarget Client client);

}
