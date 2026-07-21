package com.oscar.proyectPilot.service.impl;

import com.oscar.proyectPilot.dtoRequest.CreateIncidentRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateIncidentRequest;
import com.oscar.proyectPilot.dtoResponse.IncidentResponse;
import com.oscar.proyectPilot.entity.Incident;
import com.oscar.proyectPilot.entity.Task;
import com.oscar.proyectPilot.exception.ResourceNotFoundException;
import com.oscar.proyectPilot.mapper.IncidentMapper;
import com.oscar.proyectPilot.repository.IncidentRepository;
import com.oscar.proyectPilot.repository.TaskRepository;
import com.oscar.proyectPilot.service.IncidentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class IncidentServiceImpl implements IncidentService {

    private final IncidentRepository incidentRepository;
    private final TaskRepository taskRepository;
    private final IncidentMapper incidentMapper;

    @Override
    public List<IncidentResponse> findAll() {
        return incidentRepository.findAll()
                .stream()
                .map(incidentMapper::toResponse)
                .toList();
    }

    @Override
    public IncidentResponse findById(Long id) {

        Incident incident = incidentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Incident not found with id: " + id));

        return incidentMapper.toResponse(incident);
    }

    @Override
    public IncidentResponse create(CreateIncidentRequest request) {

        Task task = taskRepository.findById(request.getTaskId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Task not found with id: " + request.getTaskId()));

        Incident incident = incidentMapper.toEntity(request);

        incident.setTask(task);

        incident = incidentRepository.save(incident);

        return incidentMapper.toResponse(incident);
    }

    @Override
    public IncidentResponse update(Long id, UpdateIncidentRequest request) {

        Incident incident = incidentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Incident not found with id: " + id));

        Task task = taskRepository.findById(request.getTaskId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Task not found with id: " + request.getTaskId()));

        incidentMapper.updateEntity(request, incident);

        incident.setTask(task);

        incident = incidentRepository.save(incident);

        return incidentMapper.toResponse(incident);
    }

    @Override
    public void delete(Long id) {

        Incident incident = incidentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Incident not found with id: " + id));

        incidentRepository.delete(incident);
    }

}