package com.oscar.proyectPilot.mapper;

import com.oscar.proyectPilot.dtoRequest.CreateCompanyRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateCompanyRequest;
import com.oscar.proyectPilot.dtoResponse.CompanyResponse;
import com.oscar.proyectPilot.entity.Company;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CompanyMapper {

    CompanyResponse toResponse(Company company);

    List<CompanyResponse> toResponseList(List<Company> companies);

    Company toEntity(CreateCompanyRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(UpdateCompanyRequest request, @MappingTarget Company company);

}