package com.oscar.proyectPilot.service;

import com.oscar.proyectPilot.dtoRequest.CreateTeamProyectRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateTeamProyectRequest;
import com.oscar.proyectPilot.dtoResponse.TeamProyectResponse;

import java.util.List;

public interface TeamProyectService {

    List<TeamProyectResponse> findAll();

    TeamProyectResponse findById(Long id);

    TeamProyectResponse create(CreateTeamProyectRequest request);

    TeamProyectResponse update(Long id, UpdateTeamProyectRequest request);

    void delete(Long id);

}