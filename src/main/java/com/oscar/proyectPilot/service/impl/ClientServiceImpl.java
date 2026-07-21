package com.oscar.proyectPilot.service.impl;

import com.oscar.proyectPilot.dtoRequest.CreateClientRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateClientRequest;
import com.oscar.proyectPilot.dtoResponse.ClientResponse;
import com.oscar.proyectPilot.entity.Client;
import com.oscar.proyectPilot.entity.Company;
import com.oscar.proyectPilot.exception.ResourceNotFoundException;
import com.oscar.proyectPilot.mapper.ClientMapper;
import com.oscar.proyectPilot.repository.ClientRepository;
import com.oscar.proyectPilot.repository.CompanyRepository;
import com.oscar.proyectPilot.service.ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService {

    private final ClientRepository clientRepository;
    private final CompanyRepository companyRepository;
    private final ClientMapper clientMapper;

    @Override
    public List<ClientResponse> findAll() {
        return clientRepository.findAll()
                .stream()
                .map(clientMapper::toResponse)
                .toList();
    }

    @Override
    public ClientResponse findById(Long id) {

        Client client = clientRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Client not found with id: " + id));

        return clientMapper.toResponse(client);
    }

    @Override
    public ClientResponse create(CreateClientRequest request) {

        Company company = companyRepository.findById(request.getCompanyId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Company not found with id: " + request.getCompanyId()));

        Client client = clientMapper.toEntity(request);

        client.setCompany(company);

        client = clientRepository.save(client);

        return clientMapper.toResponse(client);
    }

    @Override
    public ClientResponse update(Long id, UpdateClientRequest request) {

        Client client = clientRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Client not found with id: " + id));

        Company company = companyRepository.findById(request.getCompanyId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Company not found with id: " + request.getCompanyId()));

        clientMapper.updateEntity(request, client);

        client.setCompany(company);

        client = clientRepository.save(client);

        return clientMapper.toResponse(client);
    }

    @Override
    public void delete(Long id) {

        Client client = clientRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Client not found with id: " + id));

        clientRepository.delete(client);
    }
}