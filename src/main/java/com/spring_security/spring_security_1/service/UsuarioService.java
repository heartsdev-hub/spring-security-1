package com.spring_security.spring_security_1.service;

import com.spring_security.spring_security_1.dto.ApiResult;
import com.spring_security.spring_security_1.dto.usuario.request.UsuarioCreateRequest;
import com.spring_security.spring_security_1.dto.usuario.response.UsuarioResponse;
import com.spring_security.spring_security_1.entity.Rol;
import com.spring_security.spring_security_1.entity.Usuario;
import com.spring_security.spring_security_1.exception.BadRequestException;
import com.spring_security.spring_security_1.exception.ConflictException;
import com.spring_security.spring_security_1.mapper.UsuarioMapper;
import com.spring_security.spring_security_1.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Arrays;

@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper usuarioMapper;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, UsuarioMapper usuarioMapper, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.usuarioMapper = usuarioMapper;
        this.passwordEncoder = passwordEncoder;
    }
    public ApiResult<UsuarioResponse> createUser(UsuarioCreateRequest usuarioCreateRequest){
        if(usuarioRepository.existsByEmail(usuarioCreateRequest.getEmail())){
            throw new ConflictException("El email ya existe.");
        }
        for(Rol rolRquest : usuarioCreateRequest.getRoles()){
            boolean exists = Arrays.stream(Rol.values()).anyMatch(
                    r -> r == rolRquest
            );
            if(!exists)
                throw new BadRequestException("El rol no existe");
        }
        Usuario usuario = usuarioMapper.usuarioCreateToUsuario(usuarioCreateRequest);
        usuario.setPassword(passwordEncoder.encode(usuarioCreateRequest.getPassword()));
        Usuario savedUsuario = usuarioRepository.save(usuario);
        return new ApiResult<>(
                true,
                "Usuario creado",
                usuarioMapper.usuarioToUsuarioResponse(savedUsuario)
        );
    }
}
