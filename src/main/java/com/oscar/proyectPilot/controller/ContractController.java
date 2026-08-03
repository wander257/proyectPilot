package com.oscar.proyectPilot.controller;

import com.oscar.proyectPilot.dtoRequest.CreateContractRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateContractRequest;
import com.oscar.proyectPilot.dtoResponse.ContractResponse;
import com.oscar.proyectPilot.service.ContractService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contracts")
@RequiredArgsConstructor
public class ContractController {

    private final ContractService contractService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','PROJECT_MANAGER','CLIENT')")
    public List<ContractResponse> findAll() {
        return contractService.findAll();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','PROJECT_MANAGER','CLIENT')")
    public ContractResponse findById(@PathVariable Long id) {
        return contractService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAnyRole('ADMIN','PROJECT_MANAGER')")
    public ContractResponse create(
            @Valid @RequestBody CreateContractRequest request) {

        return contractService.create(request);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','PROJECT_MANAGER')")
    public ContractResponse update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateContractRequest request) {

        return contractService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(@PathVariable Long id) {
        contractService.delete(id);
    }

}