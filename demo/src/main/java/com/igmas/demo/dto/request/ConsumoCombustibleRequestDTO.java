package com.igmas.demo.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record ConsumoCombustibleRequestDTO(

        @NotNull(message = "El diametro es obligatorio")
        @DecimalMin(value = "0.01", message = "El diametro debe ser mayor que cero")
        @Schema(description = "Diametro de la perforacion en pulgadas", example = "4.00")
        BigDecimal diametroPulgadas,

        @NotNull(message = "El consumo es obligatorio")
        @DecimalMin(value = "0.0001", message = "El consumo debe ser mayor que cero")
        @Schema(description = "Galones utilizados por cada metro", example = "0.4500")
        BigDecimal galonesPorMetro
) {
}