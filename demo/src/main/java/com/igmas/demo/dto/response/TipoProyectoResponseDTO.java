package com.igmas.demo.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

public record TipoProyectoResponseDTO(

        @Schema(description = "Identificador del tipo de proyecto", example = "1")
        Long id,

        @Schema(description = "Nombre del tipo de proyecto", example = "Construccion con materiales")
        String nombre,

        @Schema(description = "Porcentaje de utilidad del proyecto", example = "0.12000")
        BigDecimal porcentajeUtilidad,

        @Schema(description = "Indica si el tipo de proyecto esta activo", example = "true")
        Boolean activo
) {
}