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
    @PreAuthorize("hasAuthority('ADMIN')")
    public List<TeamProyectResponse> findAll() {
        return teamProyectService.findAll();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public TeamProyectResponse findById(@PathVariable Long id) {
        return teamProyectService.findById(id);
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    @ResponseStatus(HttpStatus.CREATED)
    public TeamProyectResponse create(
            @Valid @RequestBody CreateTeamProyectRequest request) {

        return teamProyectService.create(request);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public TeamProyectResponse update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateTeamProyectRequest request) {

        return teamProyectService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        teamProyectService.delete(id);
    }
}