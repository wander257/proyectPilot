package com.oscar.proyectPilot.service.impl;

import com.oscar.proyectPilot.dtoRequest.CreateProyectRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateProyectRequest;
import com.oscar.proyectPilot.dtoResponse.ProyectResponse;
import com.oscar.proyectPilot.entity.Client;
import com.oscar.proyectPilot.entity.Company;
import com.oscar.proyectPilot.entity.Contract;
import com.oscar.proyectPilot.entity.Proyect;
import com.oscar.proyectPilot.exception.BusinessException;
import com.oscar.proyectPilot.exception.ResourceNotFoundException;
import com.oscar.proyectPilot.mapper.ProyectMapper;
import com.oscar.proyectPilot.repository.ClientRepository;
import com.oscar.proyectPilot.repository.CompanyRepository;
import com.oscar.proyectPilot.repository.ContractRepository;
import com.oscar.proyectPilot.repository.ProyectRepository;
import com.oscar.proyectPilot.service.ProyectService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProyectServiceImpl implements ProyectService {

    private final ProyectRepository proyectRepository;
    private final CompanyRepository companyRepository;
    private final ClientRepository clientRepository;
    private final ContractRepository contractRepository;
    private final ProyectMapper proyectMapper;

    @Override
    public List<ProyectResponse> findAll() {

        return proyectRepository.findAll()
                .stream()
                .map(proyectMapper::toResponse)
                .toList();
    }

    @Override
    public ProyectResponse findById(Long id) {

        Proyect proyect = proyectRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Proyect not found with id: " + id));

        return proyectMapper.toResponse(proyect);
    }

    @Override
    public ProyectResponse create(CreateProyectRequest request) {

        Company company = companyRepository.findById(request.getCompanyId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Company not found with id: " + request.getCompanyId()));

        Client client = clientRepository.findById(request.getClientId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Client not found with id: " + request.getClientId()));

        Contract contract = contractRepository.findById(request.getContractId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Contract not found with id: " + request.getContractId()));

        validateClientBelongsToCompany(client, company);
        validateContractBelongsToCompany(contract, company);
        validateContractBelongsToClient(contract, client);

        Proyect proyect = proyectMapper.toEntity(request);

        proyect.setCompany(company);
        proyect.setClient(client);
        proyect.setContract(contract);

        proyect = proyectRepository.save(proyect);

        return proyectMapper.toResponse(proyect);
    }

    @Override
    public ProyectResponse update(Long id, UpdateProyectRequest request) {

        Proyect proyect = proyectRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Proyect not found with id: " + id));

        Company company = companyRepository.findById(request.getCompanyId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Company not found with id: " + request.getCompanyId()));

        Client client = clientRepository.findById(request.getClientId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Client not found with id: " + request.getClientId()));

        Contract contract = contractRepository.findById(request.getContractId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Contract not found with id: " + request.getContractId()));

        validateClientBelongsToCompany(client, company);
        validateContractBelongsToCompany(contract, company);
        validateContractBelongsToClient(contract, client);

        proyectMapper.updateEntity(request, proyect);

        proyect.setCompany(company);
        proyect.setClient(client);
        proyect.setContract(contract);

        proyect = proyectRepository.save(proyect);

        return proyectMapper.toResponse(proyect);
    }

    @Override
    public void delete(Long id) {

        Proyect proyect = proyectRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Proyect not found with id: " + id));

        proyectRepository.delete(proyect);
    }

    private void validateClientBelongsToCompany(Client client, Company company) {

        if (!client.getCompany().getId().equals(company.getId())) {
            throw new BusinessException(
                    "The selected client does not belong to the selected company.");
        }
    }

    private void validateContractBelongsToCompany(Contract contract, Company company) {

        if (!contract.getCompany().getId().equals(company.getId())) {
            throw new BusinessException(
                    "The selected contract does not belong to the selected company.");
        }
    }

    private void validateContractBelongsToClient(Contract contract, Client client) {

        if (!contract.getClient().getId().equals(client.getId())) {
            throw new BusinessException(
                    "The selected contract does not belong to the selected client.");
        }
    }

}