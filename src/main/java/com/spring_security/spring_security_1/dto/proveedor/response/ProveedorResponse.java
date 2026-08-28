package com.spring_security.spring_security_1.dto.proveedor.response;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;
import java.util.UUID;

@AllArgsConstructor
@Getter
public class ProveedorResponse {
    private UUID id;
    private String nombre;
    private LocalDate created_at;
    private LocalDate updated_at;
}
