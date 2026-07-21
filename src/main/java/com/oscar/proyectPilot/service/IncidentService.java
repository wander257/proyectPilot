package com.oscar.proyectPilot.service;

import com.oscar.proyectPilot.dtoRequest.CreateIncidentRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateIncidentRequest;
import com.oscar.proyectPilot.dtoResponse.IncidentResponse;

import java.util.List;

public interface IncidentService {

    List<IncidentResponse> findAll();

    IncidentResponse findById(Long id);

    IncidentResponse create(CreateIncidentRequest request);

    IncidentResponse update(Long id, UpdateIncidentRequest request);

    void delete(Long id);

}