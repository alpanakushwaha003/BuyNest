package com.OfBizMart.ecommerce.service;

import org.springframework.stereotype.Service;
import com.OfBizMart.ecommerce.dto.*;
import com.OfBizMart.ecommerce.entity.User;
import com.OfBizMart.ecommerce.repository.UserRepository;

@Service
public class UserService {
    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public GetUserDTO createUser(CreateUserDTO dto) {
        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setPhone(dto.getPhone());
        User savedUser = userRepository.save(user);
        return mapToGetDTO(savedUser);
    }

    public GetUserDTO updateUser(Long id, UpdateUserDTO dto) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        user.setName(dto.getName());
        user.setPhone(dto.getPhone());
        return mapToGetDTO(userRepository.save(user));
    }

    public GetUserDTO getUserById(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        return mapToGetDTO(user);
    }

    private GetUserDTO mapToGetDTO(User user) {
        GetUserDTO dto = new GetUserDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setPhone(user.getPhone());
        return dto;
    }
}
