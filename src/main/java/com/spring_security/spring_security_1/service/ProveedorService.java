package com.spring_security.spring_security_1.service;

import com.spring_security.spring_security_1.dto.ApiResult;
import com.spring_security.spring_security_1.dto.proveedor.request.ProveedorCreateRequest;
import com.spring_security.spring_security_1.dto.proveedor.response.ProveedorResponse;
import com.spring_security.spring_security_1.entity.Proveedor;
import com.spring_security.spring_security_1.mapper.ProveedorMapper;
import com.spring_security.spring_security_1.repository.ProveedorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProveedorService {
    private final ProveedorRepository proveedorRepository;
    private final ProveedorMapper proveedorMapper;

    public ProveedorService(ProveedorRepository proveedorRepository, ProveedorMapper proveedorMapper) {
        this.proveedorRepository = proveedorRepository;
        this.proveedorMapper = proveedorMapper;
    }
    public ApiResult<List<ProveedorResponse>> allProveedor(){
        List<Proveedor> allProveedor = proveedorRepository.findAll();
        return new ApiResult<>(
                true,
                "Lista de proveedores",
                allProveedor.stream().map(
                        proveedorMapper::toProveedorResponse
                ).toList()
        );
    }
    public ApiResult<ProveedorResponse> createProveedor(ProveedorCreateRequest proveedorCreateRequest){
        Proveedor proveedor = proveedorRepository.save(
                proveedorMapper.toProveedor(proveedorCreateRequest)
        );
        return new ApiResult<>(
                true,
                "El proveedor se ha crado",
                proveedorMapper.toProveedorResponse(proveedor)
        );
    }
}
