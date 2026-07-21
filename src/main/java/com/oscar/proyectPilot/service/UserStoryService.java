package com.oscar.proyectPilot.service;

import com.oscar.proyectPilot.dtoRequest.CreateUserStoryRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateUserStoryRequest;
import com.oscar.proyectPilot.dtoResponse.UserStoryResponse;

import java.util.List;

public interface UserStoryService {

    List<UserStoryResponse> findAll();

    UserStoryResponse findById(Long id);

    UserStoryResponse create(CreateUserStoryRequest request);

    UserStoryResponse update(Long id, UpdateUserStoryRequest request);

    void delete(Long id);

}