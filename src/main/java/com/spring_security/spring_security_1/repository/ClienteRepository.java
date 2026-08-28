package com.spring_security.spring_security_1.repository;

import com.spring_security.spring_security_1.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ClienteRepository extends JpaRepository<Cliente, UUID> {
    boolean existsByNumeroDocumento(String numeroDocumento);
}
