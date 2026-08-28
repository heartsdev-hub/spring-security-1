package com.spring_security.spring_security_1.dto.compra.request;

import com.spring_security.spring_security_1.dto.TipoDescuento;
import com.spring_security.spring_security_1.dto.detalleCompra.request.DetalleCompraCreateRequest;
import com.spring_security.spring_security_1.dto.proveedor.response.ProveedorResponse;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CompraCreateRequest {
    @NotBlank(message = "Se requiere el proveedor")
    private String proveedor;
    @NotBlank(message = "Se requiere el cliente")
    private String cliente;
    private TipoDescuento tipoDescuento;
    private double descuento;
    private Set<DetalleCompraCreateRequest> detalleCompra = new HashSet<>();
}
