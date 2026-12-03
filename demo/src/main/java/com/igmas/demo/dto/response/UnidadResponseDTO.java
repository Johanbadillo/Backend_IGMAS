package com.igmas.demo.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

public record UnidadResponseDTO(

        @Schema(description = "Identificador de la unidad", example = "1")
        Long id,

        @Schema(description = "Nombre de la unidad de medida", example = "dia")
        String nombre
) {
}