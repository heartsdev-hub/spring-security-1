package com.spring_security.spring_security_1.service;

import com.spring_security.spring_security_1.config.JwtService;
import com.spring_security.spring_security_1.dto.auth.AuthRequest;
import com.spring_security.spring_security_1.dto.auth.AuthResponse;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthService(JwtService jwtService, AuthenticationManager authenticationManager) {
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }
    public AuthResponse login(AuthRequest authRequest){
        try{
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            authRequest.getEmail(),
                            authRequest.getPassword()
                    )
            );
        }catch (AuthenticationException e){
            throw new BadCredentialsException("El email o contraseña son incorrectos");
        }
        return new AuthResponse(jwtService.generateToken(authRequest.getEmail()));
    }
}
