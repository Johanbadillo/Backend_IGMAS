package com.igmas.demo.repository.projection;

import java.math.BigDecimal;

public interface CotizacionResumenView {
    Long getIdCotizacion();
    String getCodigoCotizacion();
    BigDecimal getCostosDirectos();
    BigDecimal getAdministracion();
    BigDecimal getImprevistos();
    BigDecimal getUtilidad();
    BigDecimal getIva();
    BigDecimal getTotalCotizacion();
    BigDecimal getMetrosPlaneados();
    BigDecimal getDiasPlaneados();
    BigDecimal getRendimientoPlaneado();
}
