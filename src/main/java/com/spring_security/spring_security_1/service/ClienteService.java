package com.spring_security.spring_security_1.service;

import com.spring_security.spring_security_1.dto.ApiResult;
import com.spring_security.spring_security_1.dto.cliente.request.ClienteCreateRequest;
import com.spring_security.spring_security_1.dto.cliente.response.ClienteResponse;
import com.spring_security.spring_security_1.entity.Cliente;
import com.spring_security.spring_security_1.exception.ConflictException;
import com.spring_security.spring_security_1.mapper.ClienteMapper;
import com.spring_security.spring_security_1.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {
    private final ClienteRepository clienteRepository;
    private final ClienteMapper clienteMapper;

    public ClienteService(ClienteRepository clienteRepository, ClienteMapper clienteMapper) {
        this.clienteRepository = clienteRepository;
        this.clienteMapper = clienteMapper;
    }
    public ApiResult<List<ClienteResponse>>allCliente(){
        List<Cliente> clientes = clienteRepository.findAll();
        return new ApiResult<>(
                true,
                "Lista de clientes",
                clientes.stream().map(
                        cliente -> clienteMapper.toClienteResponse(cliente)
                ).toList()
        );
    }
    public ApiResult<ClienteResponse> createCliente(ClienteCreateRequest clienteCreateRequest){
        if(clienteRepository.existsByNumeroDocumento(clienteCreateRequest.getNumeroDocumento())){
            throw new ConflictException("El documento ya existe.");
        }
        Cliente cliente = clienteRepository.save(clienteMapper.toCliente(clienteCreateRequest));
        return new ApiResult<>(
                true,
                "El cliente se ha creado",
                clienteMapper.toClienteResponse(cliente)
        );
    }
}
