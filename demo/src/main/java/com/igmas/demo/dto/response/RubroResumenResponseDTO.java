package com.igmas.demo.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

public record RubroResumenResponseDTO(
        @Schema(description = "Nombre del rubro")
        String rubro,
        @Schema(description = "Valor presupuestado del rubro")
        BigDecimal presupuestado,
        @Schema(description = "Gasto real registrado del rubro")
        BigDecimal real,
        @Schema(description = "Diferencia entre real y presupuestado")
        BigDecimal diferencia,
        @Schema(description = "Desviacion porcentual del rubro")
        BigDecimal desviacionPorcentaje,
        @Schema(description = "Semaforo: VERDE, AMARILLO o ROJO")
        String semaforo
) {
}
