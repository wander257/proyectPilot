package com.oscar.proyectPilot.service;

import com.oscar.proyectPilot.dtoRequest.CreateUserCompanyRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateUserCompanyRequest;
import com.oscar.proyectPilot.dtoResponse.UserCompanyResponse;

import java.util.List;

public interface UserCompanyService {

    List<UserCompanyResponse> findAll();

    UserCompanyResponse findById(Long id);

    UserCompanyResponse create(CreateUserCompanyRequest request);

    UserCompanyResponse update(Long id, UpdateUserCompanyRequest request);

    void delete(Long id);

}