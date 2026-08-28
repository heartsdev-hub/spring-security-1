package com.spring_security.spring_security_1.mapper;

import com.spring_security.spring_security_1.dto.compra.response.CompraResponse;
import com.spring_security.spring_security_1.entity.Compra;
import com.spring_security.spring_security_1.entity.DetalleCompra;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {
        ProductoMapper.class,
        ProveedorMapper.class,
        UsuarioMapper.class,
        ClienteMapper.class,
        DetalleCompra.class
})
public interface CompraMapper {
    @Mapping(source = "detalles", target = "compras")
    @Mapping(source = "descuentoa",target = "descuento")
    CompraResponse toCompraResponse(Compra compra);
}
