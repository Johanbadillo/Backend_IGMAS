package com.igmas.demo.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record TipoProyectoRequestDTO(

        @NotBlank(message = "El nombre es obligatorio")
        @Size(min = 2, max = 80, message = "El nombre debe tener entre 2 y 80 caracteres")
        @Schema(description = "Nombre del tipo de proyecto", example = "Construccion con materiales")
        String nombre,

        @NotNull(message = "El porcentaje de utilidad es obligatorio")
        @DecimalMin(value = "0.0", inclusive = true, message = "El porcentaje no puede ser negativo")
        @DecimalMax(value = "1.0", inclusive = true, message = "El porcentaje no puede ser mayor a 1")
        @Schema(description = "Porcentaje de utilidad en formato decimal", example = "0.12000")
        BigDecimal porcentajeUtilidad,

        @NotNull(message = "El estado activo es obligatorio")
        @Schema(description = "Indica si el tipo de proyecto esta activo", example = "true")
        Boolean activo
) {
}