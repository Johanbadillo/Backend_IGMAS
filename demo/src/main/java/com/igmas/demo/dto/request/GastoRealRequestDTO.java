package com.igmas.demo.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record GastoRealRequestDTO(

        @NotNull(message = "La cotizacion es obligatoria")
        @Positive(message = "El id de la cotizacion debe ser positivo")
        @Schema(description = "ID de la cotizacion", example = "1")
        Long idCotizacion,

        @NotNull(message = "El rubro es obligatorio")
        @Positive(message = "El id del rubro debe ser positivo")
        @Schema(description = "ID del rubro", example = "1")
        Long idRubro,

        @NotNull(message = "El valor real es obligatorio")
        @DecimalMin(value = "0.0", inclusive = true, message = "El valor no puede ser negativo")
        @Schema(description = "Valor gastado realmente", example = "5500000.00")
        BigDecimal valorReal,

        @Size(max = 250, message = "La observacion no puede superar los 250 caracteres")
        @Schema(description = "Observacion del gasto", example = "Gasto real de equipos")
        String observacion
) {
}