package com.spring_security.spring_security_1.dto.usuario.request;

import com.spring_security.spring_security_1.entity.Rol;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;

import java.util.Set;
@Data
public class UsuarioCreateRequest {
    @NotBlank(message = "se requiere el nombre")
    private String nombre;
    @Email(message = "deber ser un formato email")
    private String email;
    @Min(value = 3,message = "debe ser mayor a 3 caracteres")
    private String password;
    @NotEmpty(message = "debe enviar almenos un rol")
    private Set<Rol> roles;
}
