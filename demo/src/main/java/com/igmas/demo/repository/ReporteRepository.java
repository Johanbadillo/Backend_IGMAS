package com.igmas.demo.repository;

import com.igmas.demo.repository.projection.RubroControlView;
import com.igmas.demo.model.Cotizacion;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;
import org.springframework.data.repository.query.Param;

import java.util.List;

@org.springframework.stereotype.Repository
public interface ReporteRepository extends Repository<Cotizacion, Long> {
    @Query(value = "SELECT rubro AS rubro, valor_presupuestado AS valorPresupuestado, "
            + "valor_real AS valorReal, diferencia AS diferencia, "
            + "porcentaje_diferencia AS porcentajeDiferencia, semaforo AS semaforo "
            + "FROM vista_presupuesto_vs_real WHERE codigo_cotizacion = :codigo "
            + "ORDER BY rubro", nativeQuery = true)
    List<RubroControlView> buscarControlPorRubro(@Param("codigo") String codigo);
}
