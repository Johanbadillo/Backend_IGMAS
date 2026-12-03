package com.igmas.demo.dto.response;

import com.igmas.demo.enums.EstadoObra;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

public record ObraResponseDTO(

        @Schema(description = "Identificador de la obra", example = "1")
        Long id,

        @Schema(description = "Nombre de la obra", example = "Perforacion para anclajes de un talud")
        String nombre,

        @Schema(description = "Identificador del tipo de proyecto", example = "2")
        Long idTipoProyecto,

        @Schema(description = "Identificador de la configuracion de consumo", example = "2")
        Long idConsumoCombustible,

        @Schema(description = "Cantidad de metros planeados", example = "120.00")
        BigDecimal metrosPlaneados,

        @Schema(description = "Cantidad de dias planeados", example = "6.00")
        BigDecimal diasPlaneados,

        @Schema(description = "Estado actual de la obra", example = "EN_EJECUCION")
        EstadoObra estado
) {
}