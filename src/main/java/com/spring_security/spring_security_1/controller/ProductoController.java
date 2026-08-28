package com.spring_security.spring_security_1.controller;

import com.spring_security.spring_security_1.dto.ApiResult;
import com.spring_security.spring_security_1.dto.producto.request.ProductoCreateRequest;
import com.spring_security.spring_security_1.dto.producto.response.ProductoResponse;
import com.spring_security.spring_security_1.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/producto")
public class ProductoController {
    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }
    @GetMapping
    public ResponseEntity<ApiResult<List<ProductoResponse>>>allProduct(){
        return ResponseEntity.ok(
                productoService.allProduct()
        );
    }
    @PostMapping("/create")
    public ResponseEntity<ApiResult<ProductoResponse>> addProducto(
            @RequestBody @Valid ProductoCreateRequest productoCreateRequest
            ){
        return ResponseEntity.status(HttpStatus.CREATED).body(productoService.addProduct(productoCreateRequest));
    }
}
