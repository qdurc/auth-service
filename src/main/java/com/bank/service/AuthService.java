package com.bank.service;

import java.util.List;

import com.bank.dto.LoginRequest;
import com.bank.dto.LoginResponse;
import com.bank.dto.RegisterUserRequest;
import com.bank.dto.UserResponse;
import com.bank.entity.User;
import com.bank.mapper.UserMapper;
import com.bank.repository.UserRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.WebApplicationException;

@ApplicationScoped
public class AuthService {
    
    @Inject
    UserRepository userRepository;

    @Inject
    UserMapper userMapper;
    
    @Inject
    TokenService tokenService;

    public UserResponse register(RegisterUserRequest request) {        
        if (userRepository.existsByUserName(request.username)) {
            throw new WebApplicationException("Username already exists", 400);
        }     

        User user = new User();
        user.username = request.username.trim().toLowerCase();
        user.password = request.password;
        user.roles = request.roles;
        user.isActive = true;

        userRepository.persist(user);
        
        return userMapper.toResponse(user);
    }

    public UserResponse getByUserName(String username) {
        User foundUser = userRepository.findByUserName(username);

        if (foundUser == null) {
            throw new WebApplicationException("User not found", 404);
        }
        return userMapper.toResponse(foundUser);
    }

    public List<UserResponse> getAllUsers(){
        List<User> users = userRepository.listAll();
        return users.stream()
            .map(userMapper::toResponse)
            .toList();
    }

    public User validateCredentials(LoginRequest request) {
        User user = userRepository.findByUserName(request.username);

        if(!user.isActive) {
            throw new WebApplicationException("User is not active", 403);
        }

        if (user == null || !user.password.equals(request.password)) {
            throw new WebApplicationException("Invalid username or password", 401);
        }
        return user;
    }

    public LoginResponse login(LoginRequest request) {
        User user = validateCredentials(request);
        String token = tokenService.generateUserToken(user);

        LoginResponse response = new LoginResponse();
        response.token = token;
        response.tokenType = "Bearer";
        response.expiresIn = 3600L;
        response.username = user.username;
        response.roles = user.roles;
        
        return response;
    }

}
