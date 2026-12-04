package com.igmas.demo.repository.projection;

import java.math.BigDecimal;

public interface ControlObraView {
    BigDecimal getCostosDirectosPresupuestados();
    BigDecimal getCostosDirectosReales();
    BigDecimal getSobrecosto();
    BigDecimal getImprevistos();
    BigDecimal getUtilidadReal();
    BigDecimal getRendimientoPlaneado();
    BigDecimal getRendimientoReal();
    BigDecimal getDiferenciaRendimiento();
    BigDecimal getPorcentajeRendimiento();
}
