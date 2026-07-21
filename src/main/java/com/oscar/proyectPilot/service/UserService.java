package com.oscar.proyectPilot.service;

import com.oscar.proyectPilot.dtoRequest.CreateUserRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateUserRequest;
import com.oscar.proyectPilot.dtoResponse.UserResponse;

import java.util.List;

public interface UserService {

    List<UserResponse> findAll();

    UserResponse findById(Long id);

    UserResponse create(CreateUserRequest request);

    UserResponse update(Long id, UpdateUserRequest request);

    void delete(Long id);

}
