package com.spring_security.spring_security_1.mapper;

import com.spring_security.spring_security_1.dto.producto.request.ProductoCreateRequest;
import com.spring_security.spring_security_1.dto.producto.response.ProductoResponse;
import com.spring_security.spring_security_1.entity.Producto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {CategoriaMapper.class})
public interface ProductoMapper {
    @Mapping(target="categoria",ignore = true)
    Producto toProducto(ProductoCreateRequest productoCreateRequest);

    @Mapping(target = "categoria",source = "categoria.nombre")
    ProductoResponse toProductoResponse (Producto producto);
}
