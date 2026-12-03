package com.igmas.demo.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record HistorialPrecioResponseDTO(

        @Schema(description = "Identificador del cambio de precio", example = "1")
        Long id,

        @Schema(description = "Identificador del elemento del catalogo", example = "11")
        Long idCatalogo,

        @Schema(description = "Precio anterior del elemento", example = "16500.00")
        BigDecimal precioAnterior,

        @Schema(description = "Precio nuevo del elemento", example = "17200.00")
        BigDecimal precioNuevo,

        @Schema(description = "Fecha y hora del cambio", example = "2026-12-02T14:30:00")
        LocalDateTime fechaCambio,

        @Schema(description = "Usuario que realizo el cambio", example = "root@localhost")
        String usuario
) {
}