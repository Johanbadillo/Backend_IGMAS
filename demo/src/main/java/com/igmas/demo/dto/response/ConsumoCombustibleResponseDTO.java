package com.igmas.demo.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

public record ConsumoCombustibleResponseDTO(

        @Schema(description = "Identificador del consumo de combustible", example = "2")
        Long id,

        @Schema(description = "Diametro de la perforacion en pulgadas", example = "4.00")
        BigDecimal diametroPulgadas,

        @Schema(description = "Cantidad de galones utilizados por cada metro", example = "0.4500")
        BigDecimal galonesPorMetro
) {
}