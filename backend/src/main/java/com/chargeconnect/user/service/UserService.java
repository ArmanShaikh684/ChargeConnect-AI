package com.chargeconnect.user.service;

import org.springframework.stereotype.Service;
import com.chargeconnect.user.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.chargeconnect.user.dto.AuthResponse;
import com.chargeconnect.user.dto.UserLoginRequest;
import com.chargeconnect.user.dto.UserRegistrationRequest;
import com.chargeconnect.user.dto.UserResponse;
import com.chargeconnect.user.entity.User;
import com.chargeconnect.config.JwtService;
import org.springframework.security.authentication.BadCredentialsException;

@Service
public class UserService {
    
    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final JwtService jwtService;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public UserResponse registerUser(UserRegistrationRequest request)
    {
        if(userRepository.findByEmail(request.getEmail()).isPresent()){
            throw new RuntimeException("Email is already registered");
        }

        String encodedPassword = passwordEncoder.encode(request.getPassword());

        User user = new User();

        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPasswordHash(encodedPassword);

        User savedUser = userRepository.save(user);

        UserResponse response = new UserResponse();
        response.setId(savedUser.getId());
        response.setFullName(savedUser.getFullName());
        response.setEmail(savedUser.getEmail());

        return response;
        
    }

    public AuthResponse loginUser(UserLoginRequest request)
    {
        User user = userRepository.findByEmail(request.getEmail())
            .orElseThrow(() -> new BadCredentialsException("Invalid email or password"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
            throw new BadCredentialsException("Invalid email or password");
        }

        String token = jwtService.generateToken(user.getId());

        UserResponse userResponse = new UserResponse();
        userResponse.setId(user.getId());
        userResponse.setFullName(user.getFullName());
        userResponse.setEmail(user.getEmail());

        AuthResponse authResponse = new AuthResponse();
        authResponse.setToken(token);
        authResponse.setTokenType("Bearer");
        authResponse.setUser(userResponse);

        return authResponse;
    }

    
}
