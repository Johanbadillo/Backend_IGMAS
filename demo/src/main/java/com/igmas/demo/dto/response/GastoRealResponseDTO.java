package com.igmas.demo.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

public record GastoRealResponseDTO(

        @Schema(description = "Identificador del gasto real", example = "1")
        Long id,

        @Schema(description = "Identificador de la cotizacion", example = "1")
        Long idCotizacion,

        @Schema(description = "Identificador del rubro del gasto", example = "1")
        Long idRubro,

        @Schema(description = "Valor gastado realmente", example = "5500000.00")
        BigDecimal valorReal,

        @Schema(
                description = "Observacion del gasto real",
                example = "Gasto real de equipos"
        )
        String observacion
) {
}