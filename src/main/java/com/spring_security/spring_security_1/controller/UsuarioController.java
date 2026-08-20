package com.spring_security.spring_security_1.controller;

import com.spring_security.spring_security_1.dto.ApiResult;
import com.spring_security.spring_security_1.dto.usuario.request.UsuarioCreateRequest;
import com.spring_security.spring_security_1.dto.usuario.response.UsuarioResponse;
import com.spring_security.spring_security_1.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/usuario")
public class UsuarioController {
    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }
    @PostMapping("/create")
    public ResponseEntity<ApiResult<UsuarioResponse>> createUser(
            @RequestBody @Valid UsuarioCreateRequest usuarioCreateRequest
            ){
        return ResponseEntity.status(HttpStatus.CREATED).body(
                usuarioService.createUser(usuarioCreateRequest)
        );
    }
}
