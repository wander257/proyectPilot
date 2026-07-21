
package com.oscar.proyectPilot.service;

import com.oscar.proyectPilot.dtoRequest.CreateAcceptanceCriteriaRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateAcceptanceCriteriaRequest;
import com.oscar.proyectPilot.dtoResponse.AcceptanceCriteriaResponse;

import java.util.List;

public interface AcceptanceCriteriaService {

    List<AcceptanceCriteriaResponse> findAll();

    AcceptanceCriteriaResponse findById(Long id);

    AcceptanceCriteriaResponse create(CreateAcceptanceCriteriaRequest request);

    AcceptanceCriteriaResponse update(Long id, UpdateAcceptanceCriteriaRequest request);

    void delete(Long id);

}