package com.spring_security.spring_security_1.repository;

import com.spring_security.spring_security_1.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProductoRepository extends JpaRepository<Producto, UUID> {
}
