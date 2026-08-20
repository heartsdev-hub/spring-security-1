package com.spring_security.spring_security_1.mapper;

import com.spring_security.spring_security_1.dto.categoria.request.CategoriaCreateRequest;
import com.spring_security.spring_security_1.dto.categoria.response.CategoriaResponse;
import com.spring_security.spring_security_1.entity.Categoria;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoriaMapper {
    Categoria toCategoria(CategoriaCreateRequest categoriaCreateRequest);
    CategoriaResponse toCategoriaResponse(Categoria categoria);
}
