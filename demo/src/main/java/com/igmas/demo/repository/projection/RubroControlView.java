package com.igmas.demo.repository.projection;

import java.math.BigDecimal;

public interface RubroControlView {
    String getRubro();
    BigDecimal getValorPresupuestado();
    BigDecimal getValorReal();
    BigDecimal getDiferencia();
    BigDecimal getPorcentajeDiferencia();
    String getSemaforo();
}
