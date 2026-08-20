package com.spring_security.spring_security_1.dto.categoria.response;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@AllArgsConstructor
public class CategoriaResponse {
    private UUID id;
    private String nombre;
    private LocalDate created_at;
    private LocalDate updated_at;
}
