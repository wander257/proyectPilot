package com.oscar.proyectPilot.service.impl;

import com.oscar.proyectPilot.dtoRequest.CreateTeamProyectRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateTeamProyectRequest;
import com.oscar.proyectPilot.dtoResponse.TeamProyectResponse;
import com.oscar.proyectPilot.entity.Proyect;
import com.oscar.proyectPilot.entity.TeamProyect;
import com.oscar.proyectPilot.entity.UserCompany;
import com.oscar.proyectPilot.exception.ResourceNotFoundException;
import com.oscar.proyectPilot.mapper.TeamProyectMapper;
import com.oscar.proyectPilot.repository.ProyectRepository;
import com.oscar.proyectPilot.repository.TeamProyectRepository;
import com.oscar.proyectPilot.repository.UserCompanyRepository;
import com.oscar.proyectPilot.service.TeamProyectService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TeamProyectServiceImpl implements TeamProyectService {

    private final TeamProyectRepository teamProyectRepository;
    private final ProyectRepository proyectRepository;
    private final UserCompanyRepository userCompanyRepository;
    private final TeamProyectMapper teamProyectMapper;

    @Override
    public List<TeamProyectResponse> findAll() {
        return teamProyectRepository.findAll()
                .stream()
                .map(teamProyectMapper::toResponse)
                .toList();
    }

    @Override
    public TeamProyectResponse findById(Long id) {

        TeamProyect teamProyect = teamProyectRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("TeamProyect not found with id: " + id));

        return teamProyectMapper.toResponse(teamProyect);
    }

    @Override
    public TeamProyectResponse create(CreateTeamProyectRequest request) {

        Proyect proyect = proyectRepository.findById(request.getProyectId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Proyect not found with id: " + request.getProyectId()));

        UserCompany userCompany = userCompanyRepository.findById(request.getUserCompanyId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("UserCompany not found with id: " + request.getUserCompanyId()));

        TeamProyect teamProyect = teamProyectMapper.toEntity(request);

        teamProyect.setProyect(proyect);
        teamProyect.setUserCompany(userCompany);

        teamProyect = teamProyectRepository.save(teamProyect);

        return teamProyectMapper.toResponse(teamProyect);
    }

    @Override
    public TeamProyectResponse update(Long id, UpdateTeamProyectRequest request) {

        TeamProyect teamProyect = teamProyectRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("TeamProyect not found with id: " + id));

        Proyect proyect = proyectRepository.findById(request.getProyectId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Proyect not found with id: " + request.getProyectId()));

        UserCompany userCompany = userCompanyRepository.findById(request.getUserCompanyId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("UserCompany not found with id: " + request.getUserCompanyId()));

        teamProyectMapper.updateEntity(request, teamProyect);

        teamProyect.setProyect(proyect);
        teamProyect.setUserCompany(userCompany);

        teamProyect = teamProyectRepository.save(teamProyect);

        return teamProyectMapper.toResponse(teamProyect);
    }

    @Override
    public void delete(Long id) {

        TeamProyect teamProyect = teamProyectRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("TeamProyect not found with id: " + id));

        teamProyectRepository.delete(teamProyect);
    }

}