package com.igmas.demo.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "tipo_proyecto")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TipoProyecto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 80)
    private String nombre;

    @Column(name = "porcentaje_utilidad", nullable = false, precision = 8, scale = 5)
    private BigDecimal porcentajeUtilidad;

    @Column(nullable = false)
    private Boolean activo = true;
}