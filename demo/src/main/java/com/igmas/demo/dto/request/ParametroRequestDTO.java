package com.igmas.demo.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record ParametroRequestDTO(

        @NotBlank(message = "El codigo es obligatorio")
        @Size(min = 2, max = 50, message = "El codigo debe tener entre 2 y 50 caracteres")
        @Schema(description = "Codigo interno del parametro", example = "ADMINISTRACION")
        String codigo,

        @NotBlank(message = "El nombre es obligatorio")
        @Size(min = 2, max = 80, message = "El nombre debe tener entre 2 y 80 caracteres")
        @Schema(description = "Nombre del parametro", example = "Administracion")
        String nombre,

        @NotNull(message = "El valor es obligatorio")
        @DecimalMin(value = "0.0", inclusive = true, message = "El valor no puede ser negativo")
        @Schema(description = "Valor decimal del parametro", example = "0.100000")
        BigDecimal valor,

        @Size(max = 200, message = "La descripcion no puede superar los 200 caracteres")
        @Schema(
                description = "Descripcion del parametro",
                example = "Porcentaje aplicado a los costos directos"
        )
        String descripcion
) {
}