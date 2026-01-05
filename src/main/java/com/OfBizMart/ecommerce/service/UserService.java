package com.OfBizMart.ecommerce.service;

import org.springframework.stereotype.Service;
import com.OfBizMart.ecommerce.dto.*;
import com.OfBizMart.ecommerce.entity.User;
import com.OfBizMart.ecommerce.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;


@Service
public class UserService {
    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }
    public GetUserDTO createUser(CreateUserDTO dto) {
        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setPhone(dto.getPhone());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        return mapToGetDTO(userRepository.save(user));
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
