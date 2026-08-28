package com.spring_security.spring_security_1.dto.compra.response;

import com.spring_security.spring_security_1.dto.TipoDescuento;
import com.spring_security.spring_security_1.dto.cliente.response.ClienteResponse;
import com.spring_security.spring_security_1.dto.detalleCompra.response.DetalleCompraResponse;
import com.spring_security.spring_security_1.dto.proveedor.response.ProveedorResponse;
import com.spring_security.spring_security_1.dto.usuario.response.UsuarioResponse;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;
import java.util.Set;
import java.util.UUID;

@AllArgsConstructor
@Getter
public class CompraResponse {
    private UUID id;
    private ProveedorResponse proveedor;
    private UsuarioResponse usuario;
    private ClienteResponse cliente;
    private LocalDate fecha;
    private double subTotal;
    private TipoDescuento tipoDescuento;
    private double descuento;
    private double total;
    private Set<DetalleCompraResponse> compras;
    private LocalDate created_at;
    private LocalDate updated_at;
}
