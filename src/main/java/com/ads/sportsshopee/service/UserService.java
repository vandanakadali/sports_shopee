package com.ads.sportsshopee.service;

import com.ads.sportsshopee.dto.LoginRequest;
import com.ads.sportsshopee.dto.UserRegisterRequest;
import com.ads.sportsshopee.dto.UserResponse;

public interface UserService {
    UserResponse register(UserRegisterRequest req);
    UserResponse login(LoginRequest req);
    void changePassword(Long userId, String oldPassword, String newPassword);
}
