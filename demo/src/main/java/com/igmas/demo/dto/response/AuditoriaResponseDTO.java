package com.igmas.demo.dto.response;

import com.igmas.demo.enums.OperacionAuditoria;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

public record AuditoriaResponseDTO(

        @Schema(description = "Identificador de la auditoria", example = "1")
        Long id,

        @Schema(description = "Nombre de la tabla modificada", example = "catalogo_precio")
        String tablaAfectada,

        @Schema(description = "Tipo de operacion realizada", example = "UPDATE")
        OperacionAuditoria operacion,

        @Schema(description = "Identificador del registro afectado", example = "11")
        Long idRegistro,

        @Schema(description = "Fecha y hora de la operacion", example = "2026-12-02T14:30:00")
        LocalDateTime fecha,

        @Schema(description = "Usuario que realizo la operacion", example = "root@localhost")
        String usuario,

        @Schema(
                description = "Valor anterior del registro antes del cambio",
                example = "precio_unitario: 16500"
        )
        String valorAnterior,

        @Schema(
                description = "Valor nuevo del registro despues del cambio",
                example = "precio_unitario: 17200"
        )
        String valorNuevo
) {
}