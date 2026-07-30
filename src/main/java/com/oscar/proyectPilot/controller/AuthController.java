
package com.oscar.proyectPilot.controller;

import com.oscar.proyectPilot.dtoRequest.LoginRequest;
import com.oscar.proyectPilot.dtoResponse.LoginResponse;
import com.oscar.proyectPilot.service.AuthenticationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationService authenticationService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @Valid @RequestBody LoginRequest request) {
        System.out.println("ENTRÓ AL LOGIN");
        System.out.println("Email: " + request.getEmail());
        System.out.println("Password: " + request.getPassword());

        return ResponseEntity.ok(authenticationService.authenticate(request));
    }

}