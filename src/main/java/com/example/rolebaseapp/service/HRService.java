package com.example.rolebaseapp.service;


import com.example.rolebaseapp.dto.UserDTO;
import com.example.rolebaseapp.model.Role;
import com.example.rolebaseapp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class HRService {


    private final UserRepository userRepository;


    public List<UserDTO> getAllUsers() {
        return userRepository.findAll().stream()
                .map(UserDTO::fromUser)
                .collect(Collectors.toList());
    }


    public long getTotalUserCount() {
        return userRepository.count();
    }


    public long getUserCountByRole(String role) {
        try {
            Role roleEnum = Role.valueOf(role.toUpperCase());
            return userRepository.countByRole(roleEnum);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid role: " + role);
        }
    }
}
