package com.igmas.demo.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public record EjecucionObraRequestDTO(

        @NotNull(message = "La cotizacion es obligatoria")
        @Positive(message = "El id de la cotizacion debe ser positivo")
        @Schema(description = "ID de la cotizacion", example = "1")
        Long idCotizacion,

        @NotNull(message = "Los dias reales son obligatorios")
        @DecimalMin(value = "0.01", message = "Los dias deben ser mayores que cero")
        @Schema(description = "Dias reales de ejecucion", example = "7.00")
        BigDecimal diasReales,

        @NotNull(message = "Los metros reales son obligatorios")
        @DecimalMin(value = "0.0", inclusive = true, message = "Los metros no pueden ser negativos")
        @Schema(description = "Metros realmente ejecutados", example = "120.00")
        BigDecimal metrosReales,

        @Schema(description = "Fecha de ejecucion", example = "2026-12-02")
        LocalDate fechaEjecucion,

        @Size(max = 250, message = "La observacion no puede superar los 250 caracteres")
        @Schema(description = "Observacion de la ejecucion", example = "La obra termino en 7 dias")
        String observacion
) {
}