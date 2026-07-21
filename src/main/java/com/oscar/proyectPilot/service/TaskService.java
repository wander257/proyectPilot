package com.oscar.proyectPilot.service;

import com.oscar.proyectPilot.dtoRequest.CreateTaskRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateTaskRequest;
import com.oscar.proyectPilot.dtoResponse.TaskResponse;

import java.util.List;

public interface TaskService {

    List<TaskResponse> findAll();

    TaskResponse findById(Long id);

    TaskResponse create(CreateTaskRequest request);

    TaskResponse update(Long id, UpdateTaskRequest request);

    void delete(Long id);

}