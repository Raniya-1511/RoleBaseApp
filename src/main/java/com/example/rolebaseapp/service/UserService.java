package com.example.rolebaseapp.service;


import com.example.rolebaseapp.dto.UserDTO;
import com.example.rolebaseapp.model.User;
import com.example.rolebaseapp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class UserService {


    private final UserRepository userRepository;


    public UserDTO getCurrentUserProfile() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));


        return UserDTO.fromUser(user);
    }
}
