package com.spring_security.spring_security_1.mapper;

import com.spring_security.spring_security_1.dto.usuario.request.UsuarioCreateRequest;
import com.spring_security.spring_security_1.dto.usuario.response.UsuarioResponse;
import com.spring_security.spring_security_1.entity.Usuario;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "created_at", ignore = true)
    @Mapping(target = "updated_at", ignore = true)
    Usuario usuarioCreateToUsuario(UsuarioCreateRequest usuarioCreateRequest);

    UsuarioResponse usuarioToUsuarioResponse(Usuario usuario);
}

