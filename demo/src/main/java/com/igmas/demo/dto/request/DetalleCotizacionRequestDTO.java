package com.igmas.demo.dto.request;

import com.igmas.demo.enums.TipoCalculo;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record DetalleCotizacionRequestDTO(

        @NotNull(message = "La cotizacion es obligatoria")
        @Positive(message = "El id de la cotizacion debe ser positivo")
        @Schema(description = "ID de la cotizacion", example = "1")
        Long idCotizacion,

        @NotNull(message = "El elemento del catalogo es obligatorio")
        @Positive(message = "El id del catalogo debe ser positivo")
        @Schema(description = "ID del elemento del catalogo", example = "1")
        Long idCatalogo,

        @NotNull(message = "La cantidad es obligatoria")
        @DecimalMin(value = "0.0001", message = "La cantidad debe ser mayor que cero")
        @Schema(description = "Cantidad presupuestada", example = "6.0000")
        BigDecimal cantidad,

        @NotNull(message = "El tipo de calculo es obligatorio")
        @Schema(description = "Tipo de calculo", example = "NORMAL")
        TipoCalculo tipoCalculo
) {
}