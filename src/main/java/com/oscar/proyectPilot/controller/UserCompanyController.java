package com.oscar.proyectPilot.controller;

import com.oscar.proyectPilot.dtoRequest.CreateUserCompanyRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateUserCompanyRequest;
import com.oscar.proyectPilot.dtoResponse.UserCompanyResponse;
import com.oscar.proyectPilot.service.UserCompanyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user-companies")
@RequiredArgsConstructor
public class UserCompanyController {

    private final UserCompanyService userCompanyService;

    @GetMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    public List<UserCompanyResponse> findAll() {
        return userCompanyService.findAll();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public UserCompanyResponse findById(@PathVariable Long id) {
        return userCompanyService.findById(id);
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    @ResponseStatus(HttpStatus.CREATED)
    public UserCompanyResponse create(
            @Valid @RequestBody CreateUserCompanyRequest request) {

        return userCompanyService.create(request);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public UserCompanyResponse update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateUserCompanyRequest request) {

        return userCompanyService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        userCompanyService.delete(id);
    }
}