package com.agrovalle.controller;

import com.agrovalle.dto.LoginRequest;
import com.agrovalle.dto.LoginResponse;
import com.agrovalle.security.JwtService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtService jwtService = new JwtService();

    @PostMapping("/login")
    public LoginResponse login(
            @RequestBody LoginRequest request) {

        String token =
                jwtService.generarToken(
                        request.getCorreo());

        return new LoginResponse(token);
    }
}