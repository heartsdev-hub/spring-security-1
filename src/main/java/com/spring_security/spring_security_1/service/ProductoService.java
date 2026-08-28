package com.spring_security.spring_security_1.service;

import com.spring_security.spring_security_1.dto.ApiResult;
import com.spring_security.spring_security_1.dto.producto.request.ProductoCreateRequest;
import com.spring_security.spring_security_1.dto.producto.response.ProductoResponse;
import com.spring_security.spring_security_1.entity.Categoria;
import com.spring_security.spring_security_1.entity.Producto;
import com.spring_security.spring_security_1.exception.BadRequestException;
import com.spring_security.spring_security_1.exception.ResourceNotFoundException;
import com.spring_security.spring_security_1.mapper.ProductoMapper;
import com.spring_security.spring_security_1.repository.CategoriaRepository;
import com.spring_security.spring_security_1.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ProductoService {
    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;
    private final ProductoMapper productoMapper;

    public ProductoService(ProductoRepository productoRepository, CategoriaRepository categoriaRepository, ProductoMapper productoMapper) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
        this.productoMapper = productoMapper;
    }
    public ApiResult<List<ProductoResponse>>allProduct(){
        List<Producto> productos = productoRepository.findAll();
        return new ApiResult<>(
                true,
                "Lista de proveedores",
                productos.stream().map(
                        productoMapper::toProductoResponse
                ).toList()
        );
    }
    public ApiResult<ProductoResponse> addProduct(ProductoCreateRequest productoCreateRequest){
        UUID uuid;
        try{
            uuid = UUID.fromString(productoCreateRequest.getCategoryId());
        }catch (IllegalArgumentException exception){
            throw new BadRequestException("El ID es invalido.");
        }
        Categoria categoria = categoriaRepository.findById(uuid).orElseThrow(
                ()-> new ResourceNotFoundException("No se encontró la categoria")
        );
        Producto producto = productoMapper.toProducto(productoCreateRequest);
        producto.setCategoria(categoria);
        Producto savedProduct = productoRepository.save(producto);
        return new ApiResult<>(
                true,
                "El producto se ha creado",
                productoMapper.toProductoResponse(savedProduct)
        );
    }
}
