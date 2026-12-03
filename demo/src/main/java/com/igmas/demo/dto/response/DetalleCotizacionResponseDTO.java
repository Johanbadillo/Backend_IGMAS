package com.igmas.demo.dto.response;

import com.igmas.demo.enums.TipoCalculo;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

public record DetalleCotizacionResponseDTO(

        @Schema(description = "Identificador del detalle", example = "1")
        Long id,

        @Schema(description = "Identificador de la cotizacion", example = "1")
        Long idCotizacion,

        @Schema(description = "Identificador del elemento del catalogo", example = "1")
        Long idCatalogo,

        @Schema(description = "Cantidad presupuestada del elemento", example = "6.0000")
        BigDecimal cantidad,

        @Schema(description = "Precio utilizado en esta cotizacion", example = "450000.00")
        BigDecimal precioUnitario,

        @Schema(description = "Vida util utilizada para calcular el desgaste", example = "1000.00")
        BigDecimal vidaUtilMetros,

        @Schema(
                description = "Tipo de calculo aplicado al detalle",
                example = "NORMAL"
        )
        TipoCalculo tipoCalculo
) {
}