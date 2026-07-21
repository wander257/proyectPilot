package com.oscar.proyectPilot.service;

import com.oscar.proyectPilot.dtoRequest.CreateProyectRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateProyectRequest;
import com.oscar.proyectPilot.dtoResponse.ProyectResponse;

import java.util.List;

public interface ProyectService {

    List<ProyectResponse> findAll();

    ProyectResponse findById(Long id);

    ProyectResponse create(CreateProyectRequest request);

    ProyectResponse update(Long id, UpdateProyectRequest request);

    void delete(Long id);

}
