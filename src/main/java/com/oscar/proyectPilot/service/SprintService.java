package com.oscar.proyectPilot.service;

import com.oscar.proyectPilot.dtoRequest.CreateSprintRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateSprintRequest;
import com.oscar.proyectPilot.dtoResponse.SprintResponse;

import java.util.List;

public interface SprintService {

    List<SprintResponse> findAll();

    SprintResponse findById(Long id);

    SprintResponse create(CreateSprintRequest request);

    SprintResponse update(Long id, UpdateSprintRequest request);

    void delete(Long id);

}