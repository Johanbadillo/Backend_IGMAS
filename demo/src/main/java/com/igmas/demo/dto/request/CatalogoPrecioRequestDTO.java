package com.igmas.demo.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record CatalogoPrecioRequestDTO(

        @NotBlank(message = "El nombre es obligatorio")
        @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
        @Schema(description = "Nombre del equipo, material o servicio", example = "Compresor")
        String nombre,

        @NotNull(message = "El rubro es obligatorio")
        @Positive(message = "El id del rubro debe ser positivo")
        @Schema(description = "ID del rubro al que pertenece", example = "1")
        Long idRubro,

        @NotNull(message = "La unidad es obligatoria")
        @Positive(message = "El id de la unidad debe ser positivo")
        @Schema(description = "ID de la unidad de medida", example = "1")
        Long idUnidad,

        @NotNull(message = "El precio unitario es obligatorio")
        @DecimalMin(value = "0.0", inclusive = true, message = "El precio no puede ser negativo")
        @Schema(description = "Precio unitario del elemento", example = "450000.00")
        BigDecimal precioUnitario,

        @DecimalMin(value = "0.01", message = "La vida util debe ser mayor que cero")
        @Schema(description = "Vida util en metros para herramientas como la broca", example = "1000.00")
        BigDecimal vidaUtilMetros,

        @NotNull(message = "El estado activo es obligatorio")
        @Schema(description = "Indica si el elemento esta activo", example = "true")
        Boolean activo
) {
}