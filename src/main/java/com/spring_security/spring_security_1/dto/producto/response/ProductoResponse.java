package com.spring_security.spring_security_1.dto.producto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;

import java.util.UUID;

@AllArgsConstructor
@Getter
public class ProductoResponse {
    private UUID id;
    private String nombre;
    private BigDecimal precio;
    private int stock;
    private String categoria;
}
