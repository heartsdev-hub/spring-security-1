package com.spring_security.spring_security_1.dto.detalleCompra.request;

import com.spring_security.spring_security_1.dto.TipoDescuento;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class DetalleCompraCreateRequest {
    @NotBlank(message = "Se requiere el producto")
    private String producto;
    @Min(value = 1,message = "Se requiere la cantidad")
    private int cantidad;
    private TipoDescuento tipoDescuento;
    private double descuento;
}
