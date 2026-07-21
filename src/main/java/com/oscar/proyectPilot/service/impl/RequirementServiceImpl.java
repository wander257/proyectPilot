
package com.oscar.proyectPilot.service.impl;

import com.oscar.proyectPilot.dtoRequest.CreateRequirementRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateRequirementRequest;
import com.oscar.proyectPilot.dtoResponse.RequirementResponse;
import com.oscar.proyectPilot.entity.Proyect;
import com.oscar.proyectPilot.entity.Requirement;
import com.oscar.proyectPilot.exception.ResourceNotFoundException;
import com.oscar.proyectPilot.mapper.RequirementMapper;
import com.oscar.proyectPilot.repository.ProyectRepository;
import com.oscar.proyectPilot.repository.RequirementRepository;
import com.oscar.proyectPilot.service.RequirementService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RequirementServiceImpl implements RequirementService {

    private final RequirementRepository requirementRepository;
    private final ProyectRepository proyectRepository;
    private final RequirementMapper requirementMapper;

    @Override
    public List<RequirementResponse> findAll() {

        return requirementRepository.findAll()
                .stream()
                .map(requirementMapper::toResponse)
                .toList();
    }

    @Override
    public RequirementResponse findById(Long id) {

        Requirement requirement = requirementRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Requirement not found with id: " + id));

        return requirementMapper.toResponse(requirement);
    }

    @Override
    public RequirementResponse create(CreateRequirementRequest request) {

        Proyect proyect = proyectRepository.findById(request.getProyectId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Proyect not found with id: " + request.getProyectId()));

        Requirement requirement = requirementMapper.toEntity(request);

        requirement.setProyect(proyect);

        requirement = requirementRepository.save(requirement);

        return requirementMapper.toResponse(requirement);
    }

    @Override
    public RequirementResponse update(Long id, UpdateRequirementRequest request) {

        Requirement requirement = requirementRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Requirement not found with id: " + id));

        Proyect proyect = proyectRepository.findById(request.getProyectId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Proyect not found with id: " + request.getProyectId()));

        requirementMapper.updateEntity(request, requirement);

        requirement.setProyect(proyect);

        requirement = requirementRepository.save(requirement);

        return requirementMapper.toResponse(requirement);
    }

    @Override
    public void delete(Long id) {

        Requirement requirement = requirementRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Requirement not found with id: " + id));

        requirementRepository.delete(requirement);
    }

}