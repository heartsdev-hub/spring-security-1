package com.spring_security.spring_security_1.repository;

import com.spring_security.spring_security_1.entity.Proveedor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProveedorRepository extends JpaRepository<Proveedor, UUID> {
}
