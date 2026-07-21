package com.oscar.proyectPilot.service.impl;

import com.oscar.proyectPilot.dtoRequest.CreateSprintRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateSprintRequest;
import com.oscar.proyectPilot.dtoResponse.SprintResponse;
import com.oscar.proyectPilot.entity.Proyect;
import com.oscar.proyectPilot.entity.Sprint;
import com.oscar.proyectPilot.exception.ResourceNotFoundException;
import com.oscar.proyectPilot.mapper.SprintMapper;
import com.oscar.proyectPilot.repository.ProyectRepository;
import com.oscar.proyectPilot.repository.SprintRepository;
import com.oscar.proyectPilot.service.SprintService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SprintServiceImpl implements SprintService {

    private final SprintRepository sprintRepository;
    private final ProyectRepository proyectRepository;
    private final SprintMapper sprintMapper;

    @Override
    public List<SprintResponse> findAll() {

        return sprintRepository.findAll()
                .stream()
                .map(sprintMapper::toResponse)
                .toList();
    }

    @Override
    public SprintResponse findById(Long id) {

        Sprint sprint = sprintRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Sprint not found with id: " + id));

        return sprintMapper.toResponse(sprint);
    }

    @Override
    public SprintResponse create(CreateSprintRequest request) {

        Proyect proyect = proyectRepository.findById(request.getProyectId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Proyect not found with id: " + request.getProyectId()));

        Sprint sprint = sprintMapper.toEntity(request);

        sprint.setProyect(proyect);

        sprint = sprintRepository.save(sprint);

        return sprintMapper.toResponse(sprint);
    }

    @Override
    public SprintResponse update(Long id, UpdateSprintRequest request) {

        Sprint sprint = sprintRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Sprint not found with id: " + id));

        Proyect proyect = proyectRepository.findById(request.getProyectId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Proyect not found with id: " + request.getProyectId()));

        sprintMapper.updateEntity(request, sprint);

        sprint.setProyect(proyect);

        sprint = sprintRepository.save(sprint);

        return sprintMapper.toResponse(sprint);
    }

    @Override
    public void delete(Long id) {

        Sprint sprint = sprintRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Sprint not found with id: " + id));

        sprintRepository.delete(sprint);
    }

}