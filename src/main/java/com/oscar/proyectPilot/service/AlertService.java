package com.oscar.proyectPilot.service;

import com.oscar.proyectPilot.dtoRequest.CreateAlertRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateAlertRequest;
import com.oscar.proyectPilot.dtoResponse.AlertResponse;

import java.util.List;

public interface AlertService {

    List<AlertResponse> findAll();

    AlertResponse findById(Long id);

    AlertResponse create(CreateAlertRequest request);

    AlertResponse update(Long id, UpdateAlertRequest request);

    void delete(Long id);

}