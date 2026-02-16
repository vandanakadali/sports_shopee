package com.ads.sportsshopee.service.impl;

import com.ads.sportsshopee.dto.*;
import com.ads.sportsshopee.entity.User;
import com.ads.sportsshopee.repository.UserRepository;
import com.ads.sportsshopee.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserResponse register(UserRegisterRequest req) {
        userRepository.findByUsername(req.getUsername()).ifPresent(u -> { throw new RuntimeException("Username already exists"); });
        User user = User.builder()
                .username(req.getUsername())
                .password(passwordEncoder.encode(req.getPassword()))
                .role("CUSTOMER")
                .build();
        User saved = userRepository.save(user);
        return UserResponse.builder().id(saved.getId()).username(saved.getUsername()).role(saved.getRole()).build();
    }

    @Override
    public UserResponse login(LoginRequest req) {
        User user = userRepository.findByUsername(req.getUsername()).orElseThrow(() -> new RuntimeException("User not found"));
        if (!passwordEncoder.matches(req.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }
        return UserResponse.builder().id(user.getId()).username(user.getUsername()).role(user.getRole()).build();
    }

    @Override
    public void changePassword(Long userId, String oldPassword, String newPassword) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        if (!passwordEncoder.matches(oldPassword, user.getPassword())) {
            throw new RuntimeException("Old password is incorrect");
        }
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
    }
}
