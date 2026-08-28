package com.spring_security.spring_security_1.controller;

import com.spring_security.spring_security_1.dto.ApiResult;
import com.spring_security.spring_security_1.dto.cliente.request.ClienteCreateRequest;
import com.spring_security.spring_security_1.dto.cliente.response.ClienteResponse;
import com.spring_security.spring_security_1.service.ClienteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/cliente")
public class ClienteController {
    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }
    @GetMapping
    public ResponseEntity<ApiResult<List<ClienteResponse>>>allCliente(){
        return ResponseEntity.ok(clienteService.allCliente());
    }
    @PostMapping("/create")
    public ResponseEntity<ApiResult<ClienteResponse>> createCliente(@RequestBody @Valid ClienteCreateRequest clienteCreateRequest){
        return ResponseEntity.status(HttpStatus.CREATED).body(
                clienteService.createCliente(clienteCreateRequest)
        );
    }
}
