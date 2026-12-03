package com.igmas.demo.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

public record CatalogoPrecioResponseDTO(

        @Schema(description = "Identificador del elemento del catalogo", example = "1")
        Long id,

        @Schema(description = "Nombre del equipo, material o servicio", example = "Compresor")
        String nombre,

        @Schema(description = "Identificador del rubro al que pertenece", example = "1")
        Long idRubro,

        @Schema(description = "Identificador de la unidad de medida", example = "1")
        Long idUnidad,

        @Schema(description = "Precio actual por unidad", example = "450000.00")
        BigDecimal precioUnitario,

        @Schema(
                description = "Vida util de la herramienta expresada en metros",
                example = "1000.00"
        )
        BigDecimal vidaUtilMetros,

        @Schema(description = "Indica si el elemento esta disponible para nuevas cotizaciones", example = "true")
        Boolean activo
) {
}