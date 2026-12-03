package com.igmas.demo.repository;

import com.igmas.demo.model.CatalogoPrecio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CatalogoPrecioRepository extends JpaRepository<CatalogoPrecio, Long> {
}