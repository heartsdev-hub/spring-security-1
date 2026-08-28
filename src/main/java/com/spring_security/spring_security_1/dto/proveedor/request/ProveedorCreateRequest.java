package com.spring_security.spring_security_1.dto.proveedor.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ProveedorCreateRequest {
    @NotBlank(message = "El nombre se requiere")
    private String nombre;
}
