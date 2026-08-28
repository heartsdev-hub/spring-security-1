package com.spring_security.spring_security_1.controller;

import com.spring_security.spring_security_1.dto.ApiResult;
import com.spring_security.spring_security_1.dto.proveedor.request.ProveedorCreateRequest;
import com.spring_security.spring_security_1.dto.proveedor.response.ProveedorResponse;
import com.spring_security.spring_security_1.service.ProveedorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/proveedor")
public class ProveedorController {
    private final ProveedorService proveedorService;

    public ProveedorController(ProveedorService proveedorService) {
        this.proveedorService = proveedorService;
    }
    @GetMapping
    public ResponseEntity<ApiResult<List<ProveedorResponse>>>allProveedor(){
        return ResponseEntity.ok(
                proveedorService.allProveedor()
        );
    }
    @PostMapping("/create")
    public ResponseEntity<ApiResult<ProveedorResponse>>createProveedor(@RequestBody @Valid ProveedorCreateRequest proveedorCreateRequest){
        return ResponseEntity.status(HttpStatus.CREATED).body(proveedorService.createProveedor(proveedorCreateRequest));
    }
}
