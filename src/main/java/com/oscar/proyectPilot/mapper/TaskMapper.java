
package com.oscar.proyectPilot.mapper;

import com.oscar.proyectPilot.dtoRequest.CreateTaskRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateTaskRequest;
import com.oscar.proyectPilot.dtoResponse.TaskResponse;
import com.oscar.proyectPilot.entity.Task;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TaskMapper {

    @Mapping(target = "userStoryId", source = "userStory.id")
    @Mapping(target = "userStoryTitle", source = "userStory.title")
    @Mapping(target = "sprintId", source = "sprint.id")
    @Mapping(target = "sprintName", source = "sprint.name")
    @Mapping(target = "assignedToId", source = "assignedTo.id")
    @Mapping(target = "assignedToName", source = "assignedTo.user.firstName")
    TaskResponse toResponse(Task task);

    List<TaskResponse> toResponseList(List<Task> tasks);

    @Mapping(target = "userStory", ignore = true)
    @Mapping(target = "sprint", ignore = true)
    @Mapping(target = "assignedTo", ignore = true)
    Task toEntity(CreateTaskRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "userStory", ignore = true)
    @Mapping(target = "sprint", ignore = true)
    @Mapping(target = "assignedTo", ignore = true)
    void updateEntity(UpdateTaskRequest request, @MappingTarget Task task);

}