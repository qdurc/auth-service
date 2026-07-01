package com.bank.service;

import com.bank.entity.User;
import io.smallrye.jwt.build.Jwt;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.time.Duration;
import java.util.HashSet;

@ApplicationScoped
public class TokenService {

    @ConfigProperty(name = "mp.jwt.verify.issuer")
    String issuer;

    @ConfigProperty(name = "JWT_EXPIRATION_SECONDS", defaultValue = "3600")
    Long expirationSeconds;

    public String generateUserToken(User user) {
        return Jwt.issuer(issuer)
                .subject(user.id.toString())
                .claim("username", user.username)
                .groups(new HashSet<>(user.roles))
                .expiresIn(Duration.ofSeconds(expirationSeconds))
                .sign();
    }
}