package com.oscar.proyectPilot.controller;

import com.oscar.proyectPilot.dtoRequest.CreateTeamProyectRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateTeamProyectRequest;
import com.oscar.proyectPilot.dtoResponse.TeamProyectResponse;
import com.oscar.proyectPilot.service.TeamProyectService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/team-proyects")
@RequiredArgsConstructor
public class TeamProyectController {

    private final TeamProyectService teamProyectService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','PROJECT_MANAGER')")
    public List<TeamProyectResponse> findAll() {
        return teamProyectService.findAll();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','PROJECT_MANAGER')")
    public TeamProyectResponse findById(@PathVariable Long id) {
        return teamProyectService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAnyRole('ADMIN','PROJECT_MANAGER')")
    public TeamProyectResponse create(
            @Valid @RequestBody CreateTeamProyectRequest request) {

        return teamProyectService.create(request);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','PROJECT_MANAGER')")
    public TeamProyectResponse update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateTeamProyectRequest request) {

        return teamProyectService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(@PathVariable Long id) {
        teamProyectService.delete(id);
    }

}