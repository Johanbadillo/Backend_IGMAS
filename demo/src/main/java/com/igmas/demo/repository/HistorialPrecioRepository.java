package com.igmas.demo.repository;

import com.igmas.demo.model.HistorialPrecio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HistorialPrecioRepository extends JpaRepository<HistorialPrecio, Long> {
}