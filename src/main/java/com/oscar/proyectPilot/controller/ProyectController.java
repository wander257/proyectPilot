package com.oscar.proyectPilot.controller;

import com.oscar.proyectPilot.dtoRequest.CreateProyectRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateProyectRequest;
import com.oscar.proyectPilot.dtoResponse.ProyectResponse;
import com.oscar.proyectPilot.service.ProyectService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/proyects")
@RequiredArgsConstructor
public class ProyectController {

    private final ProyectService proyectService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','PROJECT_MANAGER','DEVELOPER','CLIENT')")
    public List<ProyectResponse> findAll() {
        return proyectService.findAll();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','PROJECT_MANAGER','DEVELOPER','CLIENT')")
    public ProyectResponse findById(@PathVariable Long id) {
        return proyectService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAnyRole('ADMIN','PROJECT_MANAGER')")
    public ProyectResponse create(
            @Valid @RequestBody CreateProyectRequest request) {

        return proyectService.create(request);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','PROJECT_MANAGER')")
    public ProyectResponse update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateProyectRequest request) {

        return proyectService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(@PathVariable Long id) {
        proyectService.delete(id);
    }

}