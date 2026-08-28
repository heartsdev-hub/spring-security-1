package com.spring_security.spring_security_1.dto.cliente.request;

import com.spring_security.spring_security_1.dto.TipoDocumento;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ClienteCreateRequest {
    @NotBlank(message = "Se requiere el nombre")
    private String nombre;
    @NotNull(message = "Se requiere el tipo de documento")
    private TipoDocumento tipoDocumento;
    @NotBlank(message = "Se requiere el numero de documento")
    private String numeroDocumento;
}
