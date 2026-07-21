package com.oscar.proyectPilot.controller;

import com.oscar.proyectPilot.dtoRequest.CreateRequirementRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateRequirementRequest;
import com.oscar.proyectPilot.dtoResponse.RequirementResponse;
import com.oscar.proyectPilot.service.RequirementService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/requirements")
@RequiredArgsConstructor
public class RequirementController {

    private final RequirementService requirementService;

    @GetMapping
    public List<RequirementResponse> findAll() {
        return requirementService.findAll();
    }

    @GetMapping("/{id}")
    public RequirementResponse findById(@PathVariable Long id) {
        return requirementService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RequirementResponse create(
            @Valid @RequestBody CreateRequirementRequest request) {

        return requirementService.create(request);
    }

    @PutMapping("/{id}")
    public RequirementResponse update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateRequirementRequest request) {

        return requirementService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        requirementService.delete(id);
    }

}