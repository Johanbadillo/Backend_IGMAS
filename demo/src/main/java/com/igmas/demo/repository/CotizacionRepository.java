package com.igmas.demo.repository;

import com.igmas.demo.model.Cotizacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CotizacionRepository extends JpaRepository<Cotizacion, Long> {

    Cotizacion findByCodigo(String codigo);
}