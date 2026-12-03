package com.igmas.demo.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

public record RubroRequestDTO(

        @NotBlank(message = "El nombre es obligatorio")
        @Size(min = 2, max = 80, message = "El nombre debe tener entre 2 y 80 caracteres")
        @Schema(description = "Nombre del rubro", example = "Equipos")
        String nombre,

        @NotNull(message = "El orden es obligatorio")
        @Positive(message = "El orden debe ser positivo")
        @Schema(description = "Orden de visualizacion del rubro", example = "1")
        Integer orden
) {
}