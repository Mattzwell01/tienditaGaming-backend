package com.example.tienditaGaming_backend.repository;

import com.example.tienditaGaming_backend.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
    List<Producto> findByCategoriaOrderById(String categoria);
}
