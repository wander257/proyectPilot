package com.oscar.proyectPilot.mapper;

import com.oscar.proyectPilot.dtoRequest.CreateUserRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateUserRequest;
import com.oscar.proyectPilot.dtoResponse.UserResponse;
import com.oscar.proyectPilot.entity.User;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserResponse toResponse(User user);

    List<UserResponse> toResponseList(List<User> users);

    User toEntity(CreateUserRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(UpdateUserRequest request, @MappingTarget User user);

}