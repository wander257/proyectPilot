package com.oscar.proyectPilot.controller;

import com.oscar.proyectPilot.dtoRequest.CreateAcceptanceCriteriaRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateAcceptanceCriteriaRequest;
import com.oscar.proyectPilot.dtoResponse.AcceptanceCriteriaResponse;
import com.oscar.proyectPilot.service.AcceptanceCriteriaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/acceptance-criteria")
@RequiredArgsConstructor
public class AcceptanceCriteriaController {

    private final AcceptanceCriteriaService acceptanceCriteriaService;

    @GetMapping
    public List<AcceptanceCriteriaResponse> findAll() {
        return acceptanceCriteriaService.findAll();
    }

    @GetMapping("/{id}")
    public AcceptanceCriteriaResponse findById(@PathVariable Long id) {
        return acceptanceCriteriaService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AcceptanceCriteriaResponse create(
            @Valid @RequestBody CreateAcceptanceCriteriaRequest request) {

        return acceptanceCriteriaService.create(request);
    }

    @PutMapping("/{id}")
    public AcceptanceCriteriaResponse update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateAcceptanceCriteriaRequest request) {

        return acceptanceCriteriaService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        acceptanceCriteriaService.delete(id);
    }

}