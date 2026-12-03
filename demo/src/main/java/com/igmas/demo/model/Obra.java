package com.igmas.demo.model;

import com.igmas.demo.enums.EstadoObra;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "obra")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Obra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String nombre;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_tipo_proyecto", nullable = false)
    private TipoProyecto idTipoProyecto;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_consumo_combustible", nullable = false)
    private ConsumoCombustible idConsumoCombustible;

    @Column(name = "metros_planeados", nullable = false, precision = 12, scale = 2)
    private BigDecimal metrosPlaneados;

    @Column(name = "dias_planeados", nullable = false, precision = 10, scale = 2)
    private BigDecimal diasPlaneados;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EstadoObra estado = EstadoObra.BORRADOR;
}