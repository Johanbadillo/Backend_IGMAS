package com.igmas.demo.dto.request;

import com.igmas.demo.enums.EstadoCotizacion;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record CotizacionRequestDTO(

        @NotNull(message = "La obra es obligatoria")
        @Positive(message = "El id de la obra debe ser positivo")
        @Schema(description = "ID de la obra relacionada", example = "1")
        Long idObra,

        @NotBlank(message = "El codigo es obligatorio")
        @Size(min = 3, max = 50, message = "El codigo debe tener entre 3 y 50 caracteres")
        @Schema(description = "Codigo de la cotizacion", example = "COT-2026-001")
        String codigo,

        @NotNull(message = "La fecha es obligatoria")
        @Schema(description = "Fecha de la cotizacion", example = "2026-12-02")
        LocalDate fecha,

        @NotNull(message = "El estado es obligatorio")
        @Schema(description = "Estado de la cotizacion", example = "BORRADOR")
        EstadoCotizacion estado,

        @Size(max = 250, message = "La observacion no puede superar los 250 caracteres")
        @Schema(description = "Observacion de la cotizacion", example = "Cotizacion inicial")
        String observacion
) {
}