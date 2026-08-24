package com.spring_security.spring_security_1.service;

import com.spring_security.spring_security_1.dto.ApiResult;
import com.spring_security.spring_security_1.dto.categoria.request.CategoriaCreateRequest;
import com.spring_security.spring_security_1.dto.categoria.response.CategoriaResponse;
import com.spring_security.spring_security_1.entity.Categoria;
import com.spring_security.spring_security_1.exception.BadRequestException;
import com.spring_security.spring_security_1.exception.ConflictException;
import com.spring_security.spring_security_1.exception.ResourceNotFoundException;
import com.spring_security.spring_security_1.mapper.CategoriaMapper;
import com.spring_security.spring_security_1.repository.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CategoriaService {
    private final CategoriaRepository categoriaRepository;
    private final CategoriaMapper categoriaMapper;

    public CategoriaService(CategoriaRepository categoriaRepository, CategoriaMapper categoriaMapper) {
        this.categoriaRepository = categoriaRepository;
        this.categoriaMapper = categoriaMapper;
    }
    public ApiResult<CategoriaResponse> createCategory(CategoriaCreateRequest categoriaCreateRequest){
            categoriaCreateRequest.setNombre(categoriaCreateRequest.getNombre().toUpperCase());
            if(categoriaRepository.existsByNombre(categoriaCreateRequest.getNombre())){
                throw new ConflictException("La categoria ya existe.");
            }
            Categoria categoria = categoriaRepository.save(categoriaMapper.toCategoria(categoriaCreateRequest));
            return new ApiResult<>(
                    true,
                    "Se ha creado la categoria",
                    categoriaMapper.toCategoriaResponse(categoria)
            );
    }
    public ApiResult<CategoriaResponse> findByIdCategoria(String id){
        UUID uuid;
        try{
            uuid = UUID.fromString(id);
        }catch (IllegalArgumentException exception){
            throw new BadRequestException("El uuid es invalido");
        }
        Categoria categoria = categoriaRepository.findById(uuid).orElseThrow(
                () -> new ResourceNotFoundException("No se encontró la categoria.")
        );
        return new ApiResult<>(
                true,"Categoria obtenido",
                categoriaMapper.toCategoriaResponse(categoria)
        );
    }
    public ApiResult<List<CategoriaResponse>>allCategories(){
        List<Categoria> categories = categoriaRepository.findAll();
        return new ApiResult<>(
                true,
                "Lista categorias",
                categories.stream().map(
                        categoriaMapper::toCategoriaResponse
                ).toList()
        );
    }
}
