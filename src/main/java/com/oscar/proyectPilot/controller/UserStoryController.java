package com.oscar.proyectPilot.controller;

import com.oscar.proyectPilot.dtoRequest.CreateUserStoryRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateUserStoryRequest;
import com.oscar.proyectPilot.dtoResponse.UserStoryResponse;
import com.oscar.proyectPilot.service.UserStoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user-stories")
@RequiredArgsConstructor
public class UserStoryController {

    private final UserStoryService userStoryService;

    @GetMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    public List<UserStoryResponse> findAll() {
        return userStoryService.findAll();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public UserStoryResponse findById(@PathVariable Long id) {
        return userStoryService.findById(id);
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    @ResponseStatus(HttpStatus.CREATED)
    public UserStoryResponse create(
            @Valid @RequestBody CreateUserStoryRequest request) {

        return userStoryService.create(request);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public UserStoryResponse update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateUserStoryRequest request) {

        return userStoryService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        userStoryService.delete(id);
    }
}