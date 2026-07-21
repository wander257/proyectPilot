package com.oscar.proyectPilot.service.impl;

import com.oscar.proyectPilot.dtoRequest.CreateUserStoryRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateUserStoryRequest;
import com.oscar.proyectPilot.dtoResponse.UserStoryResponse;
import com.oscar.proyectPilot.entity.Requirement;
import com.oscar.proyectPilot.entity.UserStory;
import com.oscar.proyectPilot.exception.ResourceNotFoundException;
import com.oscar.proyectPilot.mapper.UserStoryMapper;
import com.oscar.proyectPilot.repository.RequirementRepository;
import com.oscar.proyectPilot.repository.UserStoryRepository;
import com.oscar.proyectPilot.service.UserStoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserStoryServiceImpl implements UserStoryService {

    private final UserStoryRepository userStoryRepository;
    private final RequirementRepository requirementRepository;
    private final UserStoryMapper userStoryMapper;

    @Override
    public List<UserStoryResponse> findAll() {

        return userStoryRepository.findAll()
                .stream()
                .map(userStoryMapper::toResponse)
                .toList();
    }

    @Override
    public UserStoryResponse findById(Long id) {

        UserStory userStory = userStoryRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User Story not found with id: " + id));

        return userStoryMapper.toResponse(userStory);
    }

    @Override
    public UserStoryResponse create(CreateUserStoryRequest request) {

        Requirement requirement = requirementRepository.findById(request.getRequirementId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Requirement not found with id: " + request.getRequirementId()));

        UserStory userStory = userStoryMapper.toEntity(request);

        userStory.setRequirement(requirement);

        userStory = userStoryRepository.save(userStory);

        return userStoryMapper.toResponse(userStory);
    }

    @Override
    public UserStoryResponse update(Long id, UpdateUserStoryRequest request) {

        UserStory userStory = userStoryRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User Story not found with id: " + id));

        Requirement requirement = requirementRepository.findById(request.getRequirementId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Requirement not found with id: " + request.getRequirementId()));

        userStoryMapper.updateEntity(request, userStory);

        userStory.setRequirement(requirement);

        userStory = userStoryRepository.save(userStory);

        return userStoryMapper.toResponse(userStory);
    }

    @Override
    public void delete(Long id) {

        UserStory userStory = userStoryRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User Story not found with id: " + id));

        userStoryRepository.delete(userStory);
    }

}