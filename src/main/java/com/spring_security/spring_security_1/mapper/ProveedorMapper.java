package com.spring_security.spring_security_1.mapper;

import com.spring_security.spring_security_1.dto.proveedor.request.ProveedorCreateRequest;
import com.spring_security.spring_security_1.dto.proveedor.response.ProveedorResponse;
import com.spring_security.spring_security_1.entity.Proveedor;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProveedorMapper {
    Proveedor toProveedor(ProveedorCreateRequest proveedorCreateRequest);
    ProveedorResponse toProveedorResponse(Proveedor proveedor);
}
