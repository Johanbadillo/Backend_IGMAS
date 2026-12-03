package com.igmas.demo.dto.response;

import com.igmas.demo.enums.EstadoCotizacion;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;

public record CotizacionResponseDTO(

        @Schema(description = "Identificador de la cotizacion", example = "1")
        Long id,

        @Schema(description = "Identificador de la obra relacionada", example = "1")
        Long idObra,

        @Schema(description = "Codigo unico de la cotizacion", example = "COT-2026-001")
        String codigo,

        @Schema(description = "Fecha de creacion de la cotizacion", example = "2026-12-02")
        LocalDate fecha,

        @Schema(description = "Estado actual de la cotizacion", example = "APROBADA")
        EstadoCotizacion estado,

        @Schema(
                description = "Observacion relacionada con la cotizacion",
                example = "Cotizacion inicial del reto tecnico"
        )
        String observacion
) {
}