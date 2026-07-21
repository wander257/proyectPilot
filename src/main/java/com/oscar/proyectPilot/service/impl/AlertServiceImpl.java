package com.oscar.proyectPilot.service.impl;

import com.oscar.proyectPilot.dtoRequest.CreateAlertRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateAlertRequest;
import com.oscar.proyectPilot.dtoResponse.AlertResponse;
import com.oscar.proyectPilot.entity.Alert;
import com.oscar.proyectPilot.entity.User;
import com.oscar.proyectPilot.exception.ResourceNotFoundException;
import com.oscar.proyectPilot.mapper.AlertMapper;
import com.oscar.proyectPilot.repository.AlertRepository;
import com.oscar.proyectPilot.repository.UserRepository;
import com.oscar.proyectPilot.service.AlertService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AlertServiceImpl implements AlertService {

    private final AlertRepository alertRepository;
    private final UserRepository userRepository;
    private final AlertMapper alertMapper;

    @Override
    public List<AlertResponse> findAll() {
        return alertRepository.findAll()
                .stream()
                .map(alertMapper::toResponse)
                .toList();
    }

    @Override
    public AlertResponse findById(Long id) {

        Alert alert = alertRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Alert not found with id: " + id));

        return alertMapper.toResponse(alert);
    }

    @Override
    public AlertResponse create(CreateAlertRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found with id: " + request.getUserId()));

        Alert alert = alertMapper.toEntity(request);

        alert.setUser(user);

        alert = alertRepository.save(alert);

        return alertMapper.toResponse(alert);
    }

    @Override
    public AlertResponse update(Long id, UpdateAlertRequest request) {

        Alert alert = alertRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Alert not found with id: " + id));

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found with id: " + request.getUserId()));

        alertMapper.updateEntity(request, alert);

        alert.setUser(user);

        alert = alertRepository.save(alert);

        return alertMapper.toResponse(alert);
    }

    @Override
    public void delete(Long id) {

        Alert alert = alertRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Alert not found with id: " + id));

        alertRepository.delete(alert);
    }

}