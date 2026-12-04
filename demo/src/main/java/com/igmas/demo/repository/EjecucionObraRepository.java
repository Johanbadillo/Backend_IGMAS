package com.igmas.demo.repository;

import com.igmas.demo.model.EjecucionObra;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EjecucionObraRepository extends JpaRepository<EjecucionObra, Long> {
    Optional<EjecucionObra> findByIdCotizacionId(Long idCotizacion);
}
