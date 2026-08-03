package com.oscar.proyectPilot.controller;

import com.oscar.proyectPilot.dtoRequest.CreateSprintRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateSprintRequest;
import com.oscar.proyectPilot.dtoResponse.SprintResponse;
import com.oscar.proyectPilot.service.SprintService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sprints")
@RequiredArgsConstructor
public class SprintController {

    private final SprintService sprintService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','PROJECT_MANAGER','DEVELOPER','CLIENT')")
    public List<SprintResponse> findAll() {
        return sprintService.findAll();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','PROJECT_MANAGER','DEVELOPER','CLIENT')")
    public SprintResponse findById(@PathVariable Long id) {
        return sprintService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAnyRole('ADMIN','PROJECT_MANAGER')")
    public SprintResponse create(
            @Valid @RequestBody CreateSprintRequest request) {

        return sprintService.create(request);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','PROJECT_MANAGER')")
    public SprintResponse update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateSprintRequest request) {

        return sprintService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(@PathVariable Long id) {
        sprintService.delete(id);
    }

}