package org.example.relocare.service;

import org.example.relocare.dto.LoginRequest;
import org.example.relocare.dto.response.LoginResponse;

public interface AuthService {

    LoginResponse login(LoginRequest request);

}