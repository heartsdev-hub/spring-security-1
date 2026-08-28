package com.spring_security.spring_security_1.dto.cliente.response;

import com.spring_security.spring_security_1.dto.TipoDocumento;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;
import java.util.UUID;

@AllArgsConstructor
@Getter
public class ClienteResponse {
    private UUID id;
    private String nombre;
    private TipoDocumento tipoDocumento;
    private String numeroDocumento;
    private LocalDate created_at;
    private LocalDate updated_at;
}
