package com.spring_security.spring_security_1.controller;

import com.spring_security.spring_security_1.dto.ApiResult;
import com.spring_security.spring_security_1.dto.categoria.request.CategoriaCreateRequest;
import com.spring_security.spring_security_1.dto.categoria.response.CategoriaResponse;
import com.spring_security.spring_security_1.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/categoria")
public class CategoriaController {
    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }
    @PostMapping("/create")
    public ResponseEntity<ApiResult<CategoriaResponse>>createCategoria(
            @RequestBody @Valid CategoriaCreateRequest categoriaCreateRequest
            ){
        return ResponseEntity.status(HttpStatus.CREATED).body(
                categoriaService.createCategory(categoriaCreateRequest)
        );
    }
}
