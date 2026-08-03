package com.oscar.proyectPilot.controller;

import com.oscar.proyectPilot.dtoRequest.CreateIncidentRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateIncidentRequest;
import com.oscar.proyectPilot.dtoResponse.IncidentResponse;
import com.oscar.proyectPilot.service.IncidentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/incidents")
@RequiredArgsConstructor
public class IncidentController {

    private final IncidentService incidentService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','PROJECT_MANAGER','DEVELOPER')")
    public List<IncidentResponse> findAll() {
        return incidentService.findAll();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','PROJECT_MANAGER','DEVELOPER')")
    public IncidentResponse findById(@PathVariable Long id) {
        return incidentService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAnyRole('ADMIN','PROJECT_MANAGER','DEVELOPER')")
    public IncidentResponse create(
            @Valid @RequestBody CreateIncidentRequest request) {

        return incidentService.create(request);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','PROJECT_MANAGER','DEVELOPER')")
    public IncidentResponse update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateIncidentRequest request) {

        return incidentService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(@PathVariable Long id) {
        incidentService.delete(id);
    }

}