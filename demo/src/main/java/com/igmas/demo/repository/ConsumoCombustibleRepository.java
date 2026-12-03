package com.igmas.demo.repository;

import com.igmas.demo.model.ConsumoCombustible;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ConsumoCombustibleRepository extends JpaRepository<ConsumoCombustible, Long> {
}