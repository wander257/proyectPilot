
package com.oscar.proyectPilot.service.impl;

import com.oscar.proyectPilot.dtoRequest.CreateAcceptanceCriteriaRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateAcceptanceCriteriaRequest;
import com.oscar.proyectPilot.dtoResponse.AcceptanceCriteriaResponse;
import com.oscar.proyectPilot.entity.AcceptanceCriteria;
import com.oscar.proyectPilot.entity.UserStory;
import com.oscar.proyectPilot.exception.ResourceNotFoundException;
import com.oscar.proyectPilot.mapper.AcceptanceCriteriaMapper;
import com.oscar.proyectPilot.repository.AcceptanceCriteriaRepository;
import com.oscar.proyectPilot.repository.UserStoryRepository;
import com.oscar.proyectPilot.service.AcceptanceCriteriaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AcceptanceCriteriaServiceImpl implements AcceptanceCriteriaService {

    private final AcceptanceCriteriaRepository acceptanceCriteriaRepository;
    private final UserStoryRepository userStoryRepository;
    private final AcceptanceCriteriaMapper acceptanceCriteriaMapper;

    @Override
    public List<AcceptanceCriteriaResponse> findAll() {

        return acceptanceCriteriaRepository.findAll()
                .stream()
                .map(acceptanceCriteriaMapper::toResponse)
                .toList();
    }

    @Override
    public AcceptanceCriteriaResponse findById(Long id) {

        AcceptanceCriteria acceptanceCriteria = acceptanceCriteriaRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Acceptance Criteria not found with id: " + id));

        return acceptanceCriteriaMapper.toResponse(acceptanceCriteria);
    }

    @Override
    public AcceptanceCriteriaResponse create(CreateAcceptanceCriteriaRequest request) {

        UserStory userStory = userStoryRepository.findById(request.getUserStoryId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User Story not found with id: " + request.getUserStoryId()));

        AcceptanceCriteria acceptanceCriteria = acceptanceCriteriaMapper.toEntity(request);

        acceptanceCriteria.setUserStory(userStory);

        acceptanceCriteria = acceptanceCriteriaRepository.save(acceptanceCriteria);

        return acceptanceCriteriaMapper.toResponse(acceptanceCriteria);
    }

    @Override
    public AcceptanceCriteriaResponse update(Long id, UpdateAcceptanceCriteriaRequest request) {

        AcceptanceCriteria acceptanceCriteria = acceptanceCriteriaRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Acceptance Criteria not found with id: " + id));

        UserStory userStory = userStoryRepository.findById(request.getUserStoryId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User Story not found with id: " + request.getUserStoryId()));

        acceptanceCriteriaMapper.updateEntity(request, acceptanceCriteria);

        acceptanceCriteria.setUserStory(userStory);

        acceptanceCriteria = acceptanceCriteriaRepository.save(acceptanceCriteria);

        return acceptanceCriteriaMapper.toResponse(acceptanceCriteria);
    }

    @Override
    public void delete(Long id) {

        AcceptanceCriteria acceptanceCriteria = acceptanceCriteriaRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Acceptance Criteria not found with id: " + id));

        acceptanceCriteriaRepository.delete(acceptanceCriteria);
    }

}