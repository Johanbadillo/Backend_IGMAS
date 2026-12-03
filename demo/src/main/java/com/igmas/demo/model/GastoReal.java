package com.igmas.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(
        name = "gasto_real",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"id_cotizacion", "id_rubro"})
        }
)
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class GastoReal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cotizacion", nullable = false)
    private Cotizacion idCotizacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_rubro", nullable = false)
    private Rubro idRubro;

    @Column(name = "valor_real", nullable = false, precision = 15, scale = 2)
    private BigDecimal valorReal;

    @Column(length = 250)
    private String observacion;
}