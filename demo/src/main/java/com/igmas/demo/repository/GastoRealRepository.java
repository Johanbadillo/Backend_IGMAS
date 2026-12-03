package com.igmas.demo.repository;

import com.igmas.demo.model.GastoReal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GastoRealRepository extends JpaRepository<GastoReal, Long> {
}