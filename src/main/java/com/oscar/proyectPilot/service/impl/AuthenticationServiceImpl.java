package com.oscar.proyectPilot.service.impl;

import com.oscar.proyectPilot.dtoRequest.LoginRequest;
import com.oscar.proyectPilot.dtoResponse.LoginResponse;
import com.oscar.proyectPilot.entity.User;
import com.oscar.proyectPilot.exception.BusinessException;
import com.oscar.proyectPilot.repository.UserRepository;
import com.oscar.proyectPilot.security.JwtService;
import com.oscar.proyectPilot.service.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;
@Service
@RequiredArgsConstructor
public class AuthenticationServiceImpl implements AuthenticationService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;


    @Override
    public LoginResponse authenticate(LoginRequest request) {

        System.out.println("Email recibido: " + request.getEmail());
        System.out.println("Password recibida: " + request.getPassword());

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new BusinessException("Invalid email or password"));

        System.out.println("Email BD: " + user.getEmail());
        System.out.println("Password BD: " + user.getPassword());

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new BusinessException("Invalid email or password");
        }

        String token = jwtService.generateToken(user.getEmail());

        return LoginResponse.builder()
                .token(token)
                .build();
    }

}