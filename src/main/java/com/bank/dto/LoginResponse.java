package com.bank.dto;

import java.util.List;

public class LoginResponse {
    public String token;
    public String tokenType;
    public Long expiresIn;
    public String username;
    public List<String> roles;
}
