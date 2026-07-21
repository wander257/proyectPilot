
package com.oscar.proyectPilot.service.impl;

import com.oscar.proyectPilot.dtoRequest.CreateCompanyRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateCompanyRequest;
import com.oscar.proyectPilot.dtoResponse.CompanyResponse;
import com.oscar.proyectPilot.entity.Company;
import com.oscar.proyectPilot.exception.ResourceNotFoundException;
import com.oscar.proyectPilot.mapper.CompanyMapper;
import com.oscar.proyectPilot.repository.CompanyRepository;
import com.oscar.proyectPilot.service.CompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CompanyServiceImpl implements CompanyService {

    private final CompanyRepository companyRepository;
    private final CompanyMapper companyMapper;

    @Override
    public List<CompanyResponse> findAll() {

        return companyRepository.findAll()
                .stream()
                .map(companyMapper::toResponse)
                .toList();
    }

    @Override
    public CompanyResponse findById(Long id) {

        Company company = companyRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Company not found with id: " + id));

        return companyMapper.toResponse(company);
    }

    @Override
    public CompanyResponse create(CreateCompanyRequest request) {

        Company company = companyMapper.toEntity(request);

        company = companyRepository.save(company);

        return companyMapper.toResponse(company);
    }

    @Override
    public CompanyResponse update(Long id, UpdateCompanyRequest request) {

        Company company = companyRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Company not found with id: " + id));

        companyMapper.updateEntity(request, company);

        company = companyRepository.save(company);

        return companyMapper.toResponse(company);
    }

    @Override
    public void delete(Long id) {

        Company company = companyRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Company not found with id: " + id));

        companyRepository.delete(company);
    }

}