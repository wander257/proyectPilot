package com.oscar.proyectPilot.controller;

import com.oscar.proyectPilot.dtoRequest.CreateAcceptanceCriteriaRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateAcceptanceCriteriaRequest;
import com.oscar.proyectPilot.dtoResponse.AcceptanceCriteriaResponse;
import com.oscar.proyectPilot.service.AcceptanceCriteriaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/acceptance-criteria")
@RequiredArgsConstructor
public class AcceptanceCriteriaController {

    private final AcceptanceCriteriaService acceptanceCriteriaService;

    @GetMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    public List<AcceptanceCriteriaResponse> findAll() {
        return acceptanceCriteriaService.findAll();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public AcceptanceCriteriaResponse findById(@PathVariable Long id) {
        return acceptanceCriteriaService.findById(id);
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    @ResponseStatus(HttpStatus.CREATED)
    public AcceptanceCriteriaResponse create(
            @Valid @RequestBody CreateAcceptanceCriteriaRequest request) {

        return acceptanceCriteriaService.create(request);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public AcceptanceCriteriaResponse update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateAcceptanceCriteriaRequest request) {

        return acceptanceCriteriaService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        acceptanceCriteriaService.delete(id);
    }
}