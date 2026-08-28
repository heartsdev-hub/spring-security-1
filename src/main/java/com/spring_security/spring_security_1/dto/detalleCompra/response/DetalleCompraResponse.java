package com.spring_security.spring_security_1.dto.detalleCompra.response;

import com.spring_security.spring_security_1.dto.TipoDescuento;
import com.spring_security.spring_security_1.dto.producto.response.ProductoResponse;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;
import java.util.UUID;

@AllArgsConstructor
@Getter
public class DetalleCompraResponse {
    private UUID id;
    private ProductoResponse producto;
    private int cantidad;
    private double precioCompra;
    private double subTotal;
    private TipoDescuento tipoDescuento;
    private double descuento;
    private double total;
    private LocalDate created_at;
    private LocalDate updated_at;
}
