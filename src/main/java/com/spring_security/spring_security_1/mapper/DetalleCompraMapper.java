package com.spring_security.spring_security_1.mapper;

import com.spring_security.spring_security_1.dto.detalleCompra.response.DetalleCompraResponse;
import com.spring_security.spring_security_1.entity.DetalleCompra;
import com.spring_security.spring_security_1.entity.Producto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring",
uses = {
        ProductoMapper.class
})
public interface DetalleCompraMapper {
    DetalleCompraResponse toDetalleCompraResponse(DetalleCompra detalleCompra);
}
