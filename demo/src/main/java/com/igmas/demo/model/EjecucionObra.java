package com.igmas.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "ejecucion_obra")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EjecucionObra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cotizacion", nullable = false, unique = true)
    private Cotizacion idCotizacion;

    @Column(name = "dias_reales", nullable = false, precision = 10, scale = 2)
    private BigDecimal diasReales;

    @Column(name = "metros_reales", nullable = false, precision = 12, scale = 2)
    private BigDecimal metrosReales;

    @Column(name = "fecha_ejecucion")
    private LocalDate fechaEjecucion;

    @Column(length = 250)
    private String observacion;
}