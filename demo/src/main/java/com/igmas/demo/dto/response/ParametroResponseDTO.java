package com.igmas.demo.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

public record ParametroResponseDTO(

        @Schema(description = "Identificador del parametro", example = "1")
        Long id,

        @Schema(description = "Codigo interno del parametro", example = "ADMINISTRACION")
        String codigo,

        @Schema(description = "Nombre del parametro", example = "Administracion")
        String nombre,

        @Schema(description = "Valor decimal del parametro", example = "0.100000")
        BigDecimal valor,

        @Schema(
                description = "Descripcion de la forma en que se utiliza el parametro",
                example = "Porcentaje aplicado a los costos directos"
        )
        String descripcion
) {
}