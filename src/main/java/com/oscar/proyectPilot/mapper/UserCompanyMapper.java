package com.oscar.proyectPilot.mapper;

import com.oscar.proyectPilot.dtoRequest.CreateUserCompanyRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateUserCompanyRequest;
import com.oscar.proyectPilot.dtoResponse.UserCompanyResponse;
import com.oscar.proyectPilot.entity.UserCompany;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserCompanyMapper {

    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "userName", expression = "java(userCompany.getUser().getFirstName() + \" \" + userCompany.getUser().getLastName())")
    @Mapping(target = "companyId", source = "company.id")
    @Mapping(target = "companyName", source = "company.name")
    @Mapping(target = "roleId", source = "role.id")
    @Mapping(target = "roleName", source = "role.name")
    UserCompanyResponse toResponse(UserCompany userCompany);

    List<UserCompanyResponse> toResponseList(List<UserCompany> userCompanies);

    @Mapping(target = "user", ignore = true)
    @Mapping(target = "company", ignore = true)
    @Mapping(target = "role", ignore = true)
    UserCompany toEntity(CreateUserCompanyRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "company", ignore = true)
    @Mapping(target = "role", ignore = true)
    void updateEntity(UpdateUserCompanyRequest request, @MappingTarget UserCompany userCompany);

}