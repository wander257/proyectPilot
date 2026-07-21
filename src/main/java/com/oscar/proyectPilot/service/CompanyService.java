package com.oscar.proyectPilot.service;

import com.oscar.proyectPilot.dtoRequest.CreateCompanyRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateCompanyRequest;
import com.oscar.proyectPilot.dtoResponse.CompanyResponse;

import java.util.List;

public interface CompanyService {

    List<CompanyResponse> findAll();

    CompanyResponse findById(Long id);

    CompanyResponse create(CreateCompanyRequest request);

    CompanyResponse update(Long id, UpdateCompanyRequest request);

    void delete(Long id);

}