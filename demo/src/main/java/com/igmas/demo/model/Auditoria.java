package com.igmas.demo.model;

import com.igmas.demo.enums.OperacionAuditoria;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "auditoria")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Auditoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "tabla_afectada", nullable = false, length = 80)
    private String tablaAfectada;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private OperacionAuditoria operacion;

    @Column(name = "id_registro")
    private Long idRegistro;

    @Column(nullable = false)
    private LocalDateTime fecha;

    @Column(nullable = false, length = 100)
    private String usuario;

    @Column(name = "valor_anterior", columnDefinition = "json")
    private String valorAnterior;

    @Column(name = "valor_nuevo", columnDefinition = "json")
    private String valorNuevo;
}