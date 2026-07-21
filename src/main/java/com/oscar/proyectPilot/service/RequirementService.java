
package com.oscar.proyectPilot.service;

import com.oscar.proyectPilot.dtoRequest.CreateRequirementRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateRequirementRequest;
import com.oscar.proyectPilot.dtoResponse.RequirementResponse;

import java.util.List;

public interface RequirementService {

    List<RequirementResponse> findAll();

    RequirementResponse findById(Long id);

    RequirementResponse create(CreateRequirementRequest request);

    RequirementResponse update(Long id, UpdateRequirementRequest request);

    void delete(Long id);

}