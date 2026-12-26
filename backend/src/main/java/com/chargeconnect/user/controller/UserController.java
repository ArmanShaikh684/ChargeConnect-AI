package com.chargeconnect.user.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;
import com.chargeconnect.user.dto.UserRegistrationRequest;
import com.chargeconnect.user.dto.UserLoginRequest;
import com.chargeconnect.user.dto.AuthResponse;
import org.springframework.web.bind.annotation.RequestMapping;
import com.chargeconnect.user.dto.UserResponse;
import com.chargeconnect.user.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.security.core.Authentication;
import com.chargeconnect.user.entity.User;

@RequestMapping("/api/users")
@RestController
public class UserController {
    
    private final UserService userService;

    public UserController(UserService userService)
    {
        this.userService  = userService;
    }

    @PostMapping("/register")
    public UserResponse registerUser(@Valid @RequestBody UserRegistrationRequest request)
    {
        return userService.registerUser(request);
    }

    @PostMapping("/login")
    public AuthResponse loginUser(@Valid @RequestBody UserLoginRequest request)
    {
        return userService.loginUser(request);
    }

    @GetMapping("/me")
    public UserResponse getCurrentUser(Authentication authentication) {

        User user = (User) authentication.getPrincipal();

        UserResponse response = new UserResponse();

        response.setId(user.getId());
        response.setFullName(user.getFullName());
        response.setEmail(user.getEmail());

        return response;
    }
    
}
