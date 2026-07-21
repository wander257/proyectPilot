package com.oscar.proyectPilot.service.impl;

import com.oscar.proyectPilot.dtoRequest.CreateTaskRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateTaskRequest;
import com.oscar.proyectPilot.dtoResponse.TaskResponse;
import com.oscar.proyectPilot.entity.Sprint;
import com.oscar.proyectPilot.entity.Task;
import com.oscar.proyectPilot.entity.UserCompany;
import com.oscar.proyectPilot.entity.UserStory;
import com.oscar.proyectPilot.exception.ResourceNotFoundException;
import com.oscar.proyectPilot.mapper.TaskMapper;
import com.oscar.proyectPilot.repository.SprintRepository;
import com.oscar.proyectPilot.repository.TaskRepository;
import com.oscar.proyectPilot.repository.UserCompanyRepository;
import com.oscar.proyectPilot.repository.UserStoryRepository;
import com.oscar.proyectPilot.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final UserStoryRepository userStoryRepository;
    private final SprintRepository sprintRepository;
    private final UserCompanyRepository userCompanyRepository;
    private final TaskMapper taskMapper;

    @Override
    public List<TaskResponse> findAll() {

        return taskRepository.findAll()
                .stream()
                .map(taskMapper::toResponse)
                .toList();
    }

    @Override
    public TaskResponse findById(Long id) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Task not found with id: " + id));

        return taskMapper.toResponse(task);
    }

    @Override
    public TaskResponse create(CreateTaskRequest request) {

        UserStory userStory = userStoryRepository.findById(request.getUserStoryId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User Story not found with id: " + request.getUserStoryId()));

        Sprint sprint = null;
        if (request.getSprintId() != null) {
            sprint = sprintRepository.findById(request.getSprintId())
                    .orElseThrow(() ->
                            new ResourceNotFoundException("Sprint not found with id: " + request.getSprintId()));
        }

        UserCompany assignedTo = null;
        if (request.getAssignedToId() != null) {
            assignedTo = userCompanyRepository.findById(request.getAssignedToId())
                    .orElseThrow(() ->
                            new ResourceNotFoundException("UserCompany not found with id: " + request.getAssignedToId()));
        }

        Task task = taskMapper.toEntity(request);

        task.setUserStory(userStory);
        task.setSprint(sprint);
        task.setAssignedTo(assignedTo);

        task = taskRepository.save(task);

        return taskMapper.toResponse(task);
    }

    @Override
    public TaskResponse update(Long id, UpdateTaskRequest request) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Task not found with id: " + id));

        UserStory userStory = userStoryRepository.findById(request.getUserStoryId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User Story not found with id: " + request.getUserStoryId()));

        Sprint sprint = null;
        if (request.getSprintId() != null) {
            sprint = sprintRepository.findById(request.getSprintId())
                    .orElseThrow(() ->
                            new ResourceNotFoundException("Sprint not found with id: " + request.getSprintId()));
        }

        UserCompany assignedTo = null;
        if (request.getAssignedToId() != null) {
            assignedTo = userCompanyRepository.findById(request.getAssignedToId())
                    .orElseThrow(() ->
                            new ResourceNotFoundException("UserCompany not found with id: " + request.getAssignedToId()));
        }

        taskMapper.updateEntity(request, task);

        task.setUserStory(userStory);
        task.setSprint(sprint);
        task.setAssignedTo(assignedTo);

        task = taskRepository.save(task);

        return taskMapper.toResponse(task);
    }

    @Override
    public void delete(Long id) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Task not found with id: " + id));

        taskRepository.delete(task);
    }

}