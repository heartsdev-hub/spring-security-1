package com.spring_security.spring_security_1.controller;

import com.spring_security.spring_security_1.dto.ApiResult;
import com.spring_security.spring_security_1.dto.categoria.request.CategoriaCreateRequest;
import com.spring_security.spring_security_1.dto.categoria.response.CategoriaResponse;
import com.spring_security.spring_security_1.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
    @GetMapping
    public ResponseEntity<ApiResult<List<CategoriaResponse>>>alllCategories(){
        return ResponseEntity.ok(categoriaService.allCategories());
    }
    @GetMapping("/{category-id}")
    public ResponseEntity<ApiResult<CategoriaResponse>>findByIdCategory(@PathVariable(value = "category-id") String id){
        return ResponseEntity.ok(categoriaService.findByIdCategoria(id));
    }
}
