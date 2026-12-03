package com.igmas.demo.repository;

import com.igmas.demo.model.Parametro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ParametroRepository extends JpaRepository<Parametro, Long> {

    Parametro findByCodigo(String codigo);
}