package com.igmas.demo.dto.request;

import com.igmas.demo.enums.EstadoObra;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record ObraRequestDTO(

        @NotBlank(message = "El nombre es obligatorio")
        @Size(min = 2, max = 150, message = "El nombre debe tener entre 2 y 150 caracteres")
        @Schema(description = "Nombre de la obra", example = "Perforacion para anclajes de un talud")
        String nombre,

        @NotNull(message = "El tipo de proyecto es obligatorio")
        @Positive(message = "El id del tipo de proyecto debe ser positivo")
        @Schema(description = "ID del tipo de proyecto", example = "2")
        Long idTipoProyecto,

        @NotNull(message = "El consumo de combustible es obligatorio")
        @Positive(message = "El id del consumo debe ser positivo")
        @Schema(description = "ID de la configuracion de consumo", example = "2")
        Long idConsumoCombustible,

        @NotNull(message = "Los metros planeados son obligatorios")
        @DecimalMin(value = "0.01", message = "Los metros deben ser mayores que cero")
        @Schema(description = "Metros planeados de la obra", example = "120.00")
        BigDecimal metrosPlaneados,

        @NotNull(message = "Los dias planeados son obligatorios")
        @DecimalMin(value = "0.01", message = "Los dias deben ser mayores que cero")
        @Schema(description = "Dias planeados para la obra", example = "6.00")
        BigDecimal diasPlaneados,

        @NotNull(message = "El estado de la obra es obligatorio")
        @Schema(description = "Estado actual de la obra", example = "BORRADOR")
        EstadoObra estado
) {
}