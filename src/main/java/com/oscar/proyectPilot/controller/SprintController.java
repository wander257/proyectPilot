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
    @PreAuthorize("hasAuthority('ADMIN')")
    public List<SprintResponse> findAll() {
        return sprintService.findAll();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public SprintResponse findById(@PathVariable Long id) {
        return sprintService.findById(id);
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    @ResponseStatus(HttpStatus.CREATED)
    public SprintResponse create(@Valid @RequestBody CreateSprintRequest request) {
        return sprintService.create(request);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public SprintResponse update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateSprintRequest request) {

        return sprintService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        sprintService.delete(id);
    }
}