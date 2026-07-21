
package com.oscar.proyectPilot.mapper;

import com.oscar.proyectPilot.dtoRequest.CreateAcceptanceCriteriaRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateAcceptanceCriteriaRequest;
import com.oscar.proyectPilot.dtoResponse.AcceptanceCriteriaResponse;
import com.oscar.proyectPilot.entity.AcceptanceCriteria;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AcceptanceCriteriaMapper {

    @Mapping(target = "userStoryId", source = "userStory.id")
    @Mapping(target = "userStoryTitle", source = "userStory.title")
    AcceptanceCriteriaResponse toResponse(AcceptanceCriteria acceptanceCriteria);

    List<AcceptanceCriteriaResponse> toResponseList(List<AcceptanceCriteria> acceptanceCriteriaList);

    @Mapping(target = "userStory", ignore = true)
    AcceptanceCriteria toEntity(CreateAcceptanceCriteriaRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "userStory", ignore = true)
    void updateEntity(UpdateAcceptanceCriteriaRequest request,
                      @MappingTarget AcceptanceCriteria acceptanceCriteria);

}