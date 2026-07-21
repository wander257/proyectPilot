
package com.oscar.proyectPilot.mapper;

import com.oscar.proyectPilot.dtoRequest.CreateUserStoryRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateUserStoryRequest;
import com.oscar.proyectPilot.dtoResponse.UserStoryResponse;
import com.oscar.proyectPilot.entity.UserStory;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserStoryMapper {

    @Mapping(target = "requirementId", source = "requirement.id")
    @Mapping(target = "requirementTitle", source = "requirement.title")
    UserStoryResponse toResponse(UserStory userStory);

    List<UserStoryResponse> toResponseList(List<UserStory> userStories);

    @Mapping(target = "requirement", ignore = true)
    UserStory toEntity(CreateUserStoryRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "requirement", ignore = true)
    void updateEntity(UpdateUserStoryRequest request, @MappingTarget UserStory userStory);

}