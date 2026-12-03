package org.example.relocare.service;

import org.example.relocare.dto.RegisterRequest;
import org.example.relocare.dto.response.UserResponse;
import org.example.relocare.entity.User;

public interface UserService {
    User registerCustomer(RegisterRequest request);

    UserResponse getProfile(String email);
}
