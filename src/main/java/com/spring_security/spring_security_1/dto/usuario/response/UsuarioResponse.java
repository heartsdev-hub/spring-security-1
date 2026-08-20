package com.spring_security.spring_security_1.dto.usuario.response;

import com.spring_security.spring_security_1.entity.Rol;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Set;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class UsuarioResponse {
    private UUID id;
    private String nombre;
    private String email;
    private Set<Rol> roles;
    private LocalDate created_at;
    private LocalDate updated_at;
}
