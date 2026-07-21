package com.oscar.proyectPilot.service.impl;

import com.oscar.proyectPilot.dtoRequest.CreateContractRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateContractRequest;
import com.oscar.proyectPilot.dtoResponse.ContractResponse;
import com.oscar.proyectPilot.entity.Client;
import com.oscar.proyectPilot.entity.Company;
import com.oscar.proyectPilot.entity.Contract;
import com.oscar.proyectPilot.exception.BusinessException;
import com.oscar.proyectPilot.exception.ResourceNotFoundException;
import com.oscar.proyectPilot.mapper.ContractMapper;
import com.oscar.proyectPilot.repository.ClientRepository;
import com.oscar.proyectPilot.repository.CompanyRepository;
import com.oscar.proyectPilot.repository.ContractRepository;
import com.oscar.proyectPilot.service.ContractService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ContractServiceImpl implements ContractService {

    private final ContractRepository contractRepository;
    private final CompanyRepository companyRepository;
    private final ClientRepository clientRepository;
    private final ContractMapper contractMapper;

    @Override
    public List<ContractResponse> findAll() {

        return contractRepository.findAll()
                .stream()
                .map(contractMapper::toResponse)
                .toList();
    }

    @Override
    public ContractResponse findById(Long id) {

        Contract contract = contractRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Contract not found with id: " + id));

        return contractMapper.toResponse(contract);
    }

    @Override
    public ContractResponse create(CreateContractRequest request) {

        Company company = companyRepository.findById(request.getCompanyId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Company not found with id: " + request.getCompanyId()));

        Client client = clientRepository.findById(request.getClientId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Client not found with id: " + request.getClientId()));

        validateClientBelongsToCompany(client, company);

        Contract contract = contractMapper.toEntity(request);

        contract.setCompany(company);
        contract.setClient(client);

        contract = contractRepository.save(contract);

        return contractMapper.toResponse(contract);
    }

    @Override
    public ContractResponse update(Long id, UpdateContractRequest request) {

        Contract contract = contractRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Contract not found with id: " + id));

        Company company = companyRepository.findById(request.getCompanyId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Company not found with id: " + request.getCompanyId()));

        Client client = clientRepository.findById(request.getClientId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Client not found with id: " + request.getClientId()));

        validateClientBelongsToCompany(client, company);

        contractMapper.updateEntity(request, contract);

        contract.setCompany(company);
        contract.setClient(client);

        contract = contractRepository.save(contract);

        return contractMapper.toResponse(contract);
    }

    @Override
    public void delete(Long id) {

        Contract contract = contractRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Contract not found with id: " + id));

        contractRepository.delete(contract);
    }

    private void validateClientBelongsToCompany(Client client, Company company) {

        if (!client.getCompany().getId().equals(company.getId())) {
            throw new BusinessException(
                    "The selected client does not belong to the selected company.");
        }
    }

}