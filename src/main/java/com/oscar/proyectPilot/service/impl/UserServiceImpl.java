
package com.oscar.proyectPilot.service.impl;

import com.oscar.proyectPilot.dtoRequest.CreateUserRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateUserRequest;
import com.oscar.proyectPilot.dtoResponse.UserResponse;
import com.oscar.proyectPilot.entity.User;
import com.oscar.proyectPilot.exception.ResourceNotFoundException;
import com.oscar.proyectPilot.mapper.UserMapper;
import com.oscar.proyectPilot.repository.UserRepository;
import com.oscar.proyectPilot.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public List<UserResponse> findAll() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::toResponse)
                .toList();
    }

    @Override
    public UserResponse findById(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found with id: " + id));

        return userMapper.toResponse(user);
    }

    @Override
    public UserResponse create(CreateUserRequest request) {

        User user = userMapper.toEntity(request);

        user = userRepository.save(user);

        return userMapper.toResponse(user);
    }

    @Override
    public UserResponse update(Long id, UpdateUserRequest request) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found with id: " + id));

        userMapper.updateEntity(request, user);

        user = userRepository.save(user);

        return userMapper.toResponse(user);
    }

    @Override
    public void delete(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found with id: " + id));

        userRepository.delete(user);
    }

}