package com.oscar.proyectPilot.controller;

import com.oscar.proyectPilot.dtoRequest.CreateAlertRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateAlertRequest;
import com.oscar.proyectPilot.dtoResponse.AlertResponse;
import com.oscar.proyectPilot.service.AlertService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alerts")
@RequiredArgsConstructor
public class AlertController {

    private final AlertService alertService;

    @GetMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    public List<AlertResponse> findAll() {
        return alertService.findAll();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public AlertResponse findById(@PathVariable Long id) {
        return alertService.findById(id);
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    @ResponseStatus(HttpStatus.CREATED)
    public AlertResponse create(@Valid @RequestBody CreateAlertRequest request) {
        return alertService.create(request);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public AlertResponse update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateAlertRequest request) {

        return alertService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        alertService.delete(id);
    }
}