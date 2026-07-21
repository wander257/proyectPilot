package com.oscar.proyectPilot.service;

import com.oscar.proyectPilot.dtoRequest.CreateClientRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateClientRequest;
import com.oscar.proyectPilot.dtoResponse.ClientResponse;

import java.util.List;

public interface ClientService {

    List<ClientResponse> findAll();

    ClientResponse findById(Long id);

    ClientResponse create(CreateClientRequest request);

    ClientResponse update(Long id, UpdateClientRequest request);

    void delete(Long id);

}