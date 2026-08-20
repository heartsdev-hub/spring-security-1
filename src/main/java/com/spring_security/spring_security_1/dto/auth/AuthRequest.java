package com.spring_security.spring_security_1.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AuthRequest {
    @NotBlank(message = "El email es obligatorio")
    @Email(message = "El email debe ser en el formato correcto")
    private String email;
    @Min(value = 3, message = "El password debe ser minimo 3 caracteres")
    private String password;
}
