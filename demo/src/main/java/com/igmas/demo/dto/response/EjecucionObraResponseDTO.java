package com.igmas.demo.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDate;

public record EjecucionObraResponseDTO(

        @Schema(description = "Identificador de la ejecucion", example = "1")
        Long id,

        @Schema(description = "Identificador de la cotizacion relacionada", example = "1")
        Long idCotizacion,

        @Schema(description = "Cantidad de dias reales de ejecucion", example = "7.00")
        BigDecimal diasReales,

        @Schema(description = "Cantidad de metros realmente ejecutados", example = "120.00")
        BigDecimal metrosReales,

        @Schema(description = "Fecha de ejecucion de la obra", example = "2026-12-02")
        LocalDate fechaEjecucion,

        @Schema(
                description = "Observacion sobre la ejecucion",
                example = "La obra termino en 7 dias en vez de 6"
        )
        String observacion
) {
}