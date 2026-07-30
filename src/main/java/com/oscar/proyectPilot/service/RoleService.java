package com.oscar.proyectPilot.service;

import com.oscar.proyectPilot.dtoRequest.CreateRoleRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateRoleRequest;
import com.oscar.proyectPilot.dtoResponse.RoleResponse;

import java.util.List;

public interface RoleService {

    List<RoleResponse> findAll();

    RoleResponse findById(Long id);

    RoleResponse create(CreateRoleRequest request);

    RoleResponse update(Long id, UpdateRoleRequest request);

    void delete(Long id);

}