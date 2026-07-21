package com.oscar.proyectPilot.service;

import com.oscar.proyectPilot.dtoRequest.CreateContractRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateContractRequest;
import com.oscar.proyectPilot.dtoResponse.ContractResponse;

import java.util.List;

public interface ContractService {

    List<ContractResponse> findAll();

    ContractResponse findById(Long id);

    ContractResponse create(CreateContractRequest request);

    ContractResponse update(Long id, UpdateContractRequest request);

    void delete(Long id);

}