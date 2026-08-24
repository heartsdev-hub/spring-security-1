package com.spring_security.spring_security_1.dto.producto.request;

import com.spring_security.spring_security_1.entity.Producto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ProductoCreateRequest {
    private String nombre;
    private BigDecimal precio;
    private int stock;
    private String categoryId;
}
