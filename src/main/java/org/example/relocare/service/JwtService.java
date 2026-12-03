package org.example.relocare.service;

public interface JwtService {

    String generateToken( String email);

    boolean validateToken(String email);

    String extractEmail(String token);
}
