package com.igmas.demo.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

public record RubroResponseDTO(

        @Schema(description = "Identificador del rubro", example = "1")
        Long id,

        @Schema(description = "Nombre del rubro", example = "Equipos")
        String nombre,

        @Schema(description = "Orden de visualizacion del rubro", example = "1")
        Integer orden
) {
}