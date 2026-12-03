package org.example.relocare.controller;

import org.example.relocare.dto.LoginRequest;
import org.example.relocare.dto.response.LoginResponse;
import org.example.relocare.dto.RegisterRequest;
import org.example.relocare.dto.response.UserResponse;
import org.example.relocare.entity.User;
import org.example.relocare.response.ApiResponse;
import org.example.relocare.service.AuthService;
import org.example.relocare.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;
    private final AuthService authService;

    public UserController(UserService userService, AuthService authService)
    {
        this.userService = userService;
        this.authService = authService;
    }

    @PostMapping("register")
    public User registerCustomer(@RequestBody RegisterRequest request){
        return userService.registerCustomer(request);
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(
            @RequestBody LoginRequest request) {
        LoginResponse loginResponse = authService.login(request);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        200,
                        "Login successful",
                        loginResponse
                )
        );
    }

    @GetMapping("/profile")
    public ResponseEntity<ApiResponse<UserResponse>> getProfile( Authentication authentication) {

        UserResponse user = userService.getProfile(authentication.getName());
        return ResponseEntity.ok(
                new ApiResponse<>(
                    200,
                        "Profile retrieved successfully",
                        user

                ));
    }

}
