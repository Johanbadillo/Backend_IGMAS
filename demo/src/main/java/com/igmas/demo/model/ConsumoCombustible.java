package com.igmas.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "consumo_combustible")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ConsumoCombustible {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "diametro_pulgadas", nullable = false, unique = true, precision = 5, scale = 2)
    private BigDecimal diametroPulgadas;

    @Column(name = "galones_por_metro", nullable = false, precision = 10, scale = 4)
    private BigDecimal galonesPorMetro;
}