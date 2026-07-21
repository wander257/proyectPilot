package com.oscar.proyectPilot.mapper;

import com.oscar.proyectPilot.dtoRequest.CreateContractRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateContractRequest;
import com.oscar.proyectPilot.dtoResponse.ContractResponse;
import com.oscar.proyectPilot.entity.Contract;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ContractMapper {

    @Mapping(target = "companyId", source = "company.id")
    @Mapping(target = "companyName", source = "company.name")
    @Mapping(target = "clientId", source = "client.id")
    @Mapping(target = "clientName", source = "client.name")
    ContractResponse toResponse(Contract contract);

    List<ContractResponse> toResponseList(List<Contract> contracts);

    @Mapping(target = "company", ignore = true)
    @Mapping(target = "client", ignore = true)
    Contract toEntity(CreateContractRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "company", ignore = true)
    @Mapping(target = "client", ignore = true)
    void updateEntity(UpdateContractRequest request, @MappingTarget Contract contract);

}