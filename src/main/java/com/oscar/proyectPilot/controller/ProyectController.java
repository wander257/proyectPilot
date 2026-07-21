
package com.oscar.proyectPilot.controller;

import com.oscar.proyectPilot.dtoRequest.CreateProyectRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateProyectRequest;
import com.oscar.proyectPilot.dtoResponse.ProyectResponse;
import com.oscar.proyectPilot.service.ProyectService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/proyects")
@RequiredArgsConstructor
public class ProyectController {

    private final ProyectService proyectService;

    @GetMapping
    public List<ProyectResponse> findAll() {
        return proyectService.findAll();
    }

    @GetMapping("/{id}")
    public ProyectResponse findById(@PathVariable Long id) {
        return proyectService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProyectResponse create(@Valid @RequestBody CreateProyectRequest request) {
        return proyectService.create(request);
    }

    @PutMapping("/{id}")
    public ProyectResponse update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateProyectRequest request) {

        return proyectService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        proyectService.delete(id);
    }

}