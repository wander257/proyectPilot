
package com.oscar.proyectPilot.service;

import com.oscar.proyectPilot.dtoRequest.LoginRequest;
import com.oscar.proyectPilot.dtoResponse.LoginResponse;

public interface AuthenticationService {

    LoginResponse authenticate(LoginRequest request);

}