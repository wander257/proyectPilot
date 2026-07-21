package com.oscar.proyectPilot.service.impl;

import com.oscar.proyectPilot.dtoRequest.CreateUserCompanyRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateUserCompanyRequest;
import com.oscar.proyectPilot.dtoResponse.UserCompanyResponse;
import com.oscar.proyectPilot.entity.Company;
import com.oscar.proyectPilot.entity.Role;
import com.oscar.proyectPilot.entity.User;
import com.oscar.proyectPilot.entity.UserCompany;
import com.oscar.proyectPilot.exception.ResourceNotFoundException;
import com.oscar.proyectPilot.mapper.UserCompanyMapper;
import com.oscar.proyectPilot.repository.CompanyRepository;
import com.oscar.proyectPilot.repository.RoleRepository;
import com.oscar.proyectPilot.repository.UserCompanyRepository;
import com.oscar.proyectPilot.repository.UserRepository;
import com.oscar.proyectPilot.service.UserCompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserCompanyServiceImpl implements UserCompanyService {

    private final UserCompanyRepository userCompanyRepository;
    private final UserRepository userRepository;
    private final CompanyRepository companyRepository;
    private final RoleRepository roleRepository;
    private final UserCompanyMapper userCompanyMapper;

    @Override
    public List<UserCompanyResponse> findAll() {

        return userCompanyRepository.findAll()
                .stream()
                .map(userCompanyMapper::toResponse)
                .toList();
    }

    @Override
    public UserCompanyResponse findById(Long id) {

        UserCompany userCompany = userCompanyRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("UserCompany not found with id: " + id));

        return userCompanyMapper.toResponse(userCompany);
    }

    @Override
    public UserCompanyResponse create(CreateUserCompanyRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found with id: " + request.getUserId()));

        Company company = companyRepository.findById(request.getCompanyId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Company not found with id: " + request.getCompanyId()));

        Role role = roleRepository.findById(request.getRoleId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Role not found with id: " + request.getRoleId()));

        UserCompany userCompany = userCompanyMapper.toEntity(request);

        userCompany.setUser(user);
        userCompany.setCompany(company);
        userCompany.setRole(role);

        userCompany = userCompanyRepository.save(userCompany);

        return userCompanyMapper.toResponse(userCompany);
    }

    @Override
    public UserCompanyResponse update(Long id, UpdateUserCompanyRequest request) {

        UserCompany userCompany = userCompanyRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("UserCompany not found with id: " + id));

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found with id: " + request.getUserId()));

        Company company = companyRepository.findById(request.getCompanyId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Company not found with id: " + request.getCompanyId()));

        Role role = roleRepository.findById(request.getRoleId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Role not found with id: " + request.getRoleId()));

        userCompanyMapper.updateEntity(request, userCompany);

        userCompany.setUser(user);
        userCompany.setCompany(company);
        userCompany.setRole(role);

        userCompany = userCompanyRepository.save(userCompany);

        return userCompanyMapper.toResponse(userCompany);
    }

    @Override
    public void delete(Long id) {

        UserCompany userCompany = userCompanyRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("UserCompany not found with id: " + id));

        userCompanyRepository.delete(userCompany);
    }

}