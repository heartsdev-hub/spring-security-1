package com.spring_security.spring_security_1.mapper;

import com.spring_security.spring_security_1.dto.cliente.request.ClienteCreateRequest;
import com.spring_security.spring_security_1.dto.cliente.response.ClienteResponse;
import com.spring_security.spring_security_1.entity.Cliente;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ClienteMapper {
    Cliente toCliente (ClienteCreateRequest clienteCreateRequest);
    ClienteResponse toClienteResponse(Cliente cliente);
}
