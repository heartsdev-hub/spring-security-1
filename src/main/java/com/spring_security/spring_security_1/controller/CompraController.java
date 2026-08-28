package com.spring_security.spring_security_1.controller;

import com.spring_security.spring_security_1.dto.ApiResult;
import com.spring_security.spring_security_1.dto.compra.request.CompraCreateRequest;
import com.spring_security.spring_security_1.dto.compra.response.CompraResponse;
import com.spring_security.spring_security_1.service.CompraService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/compra")
public class CompraController {
    private final CompraService compraService;

    public CompraController(CompraService compraService) {
        this.compraService = compraService;
    }
    @GetMapping
    public ResponseEntity<ApiResult<List<CompraResponse>>> allCompras(){
        return ResponseEntity.ok(compraService.allCompra());
    }
    @PostMapping("/create")
    public ResponseEntity<ApiResult<CompraResponse>>createCompra(
            @RequestBody @Valid CompraCreateRequest compraCreateRequest
            ){
        return ResponseEntity.status(HttpStatus.CREATED).body(
                compraService.createCompra(compraCreateRequest)
        );
    }
}
