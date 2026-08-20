package com.spring_security.spring_security_1.dto.categoria.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CategoriaCreateRequest {
    @NotBlank(message = "El nombre es obligatorio.")
    private String nombre;
}
