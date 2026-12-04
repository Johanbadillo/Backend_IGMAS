package com.igmas.demo.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.util.List;

public record CotizacionResumenResponseDTO(
        Long idCotizacion,
        Long idObra,
        String codigo,
        BigDecimal costosDirectos,
        BigDecimal administracionPorcentaje,
        BigDecimal administracion,
        BigDecimal imprevistosPorcentaje,
        BigDecimal imprevistos,
        BigDecimal utilidadPorcentaje,
        BigDecimal utilidad,
        BigDecimal ivaPorcentaje,
        BigDecimal iva,
        BigDecimal totalCotizacion,
        BigDecimal gastoReal,
        BigDecimal sobrecosto,
        BigDecimal utilidadReal,
        BigDecimal metrosPlaneados,
        BigDecimal diasPlaneados,
        BigDecimal rendimientoPlaneado,
        BigDecimal metrosReales,
        BigDecimal diasReales,
        BigDecimal rendimientoReal,
        BigDecimal desviacionRendimientoPorcentaje,
        List<RubroResumenResponseDTO> rubros
) {
}
