package com.igmas.demo.repository;

import com.igmas.demo.model.Cotizacion;
import com.igmas.demo.repository.projection.ControlObraView;
import com.igmas.demo.repository.projection.CotizacionResumenView;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CotizacionRepository extends JpaRepository<Cotizacion, Long> {

    Cotizacion findByCodigo(String codigo);

    List<Cotizacion> findByIdObraId(Long idObra);

    @Query(value = "SELECT id_cotizacion AS idCotizacion, codigo_cotizacion AS codigoCotizacion, "
            + "costos_directos AS costosDirectos, administracion AS administracion, "
            + "imprevistos AS imprevistos, utilidad AS utilidad, iva AS iva, "
            + "total_cotizacion AS totalCotizacion, metros_planeados AS metrosPlaneados, "
            + "dias_planeados AS diasPlaneados, rendimiento_planeado AS rendimientoPlaneado "
            + "FROM vista_resumen_cotizacion WHERE id_cotizacion = :id", nativeQuery = true)
    Optional<CotizacionResumenView> buscarResumenDesdeVista(@Param("id") Long id);

    @Query(value = "SELECT costos_directos_presupuestados AS costosDirectosPresupuestados, "
            + "costos_directos_reales AS costosDirectosReales, sobrecosto AS sobrecosto, "
            + "imprevistos AS imprevistos, utilidad_real AS utilidadReal, "
            + "rendimiento_planeado AS rendimientoPlaneado, rendimiento_real AS rendimientoReal, "
            + "diferencia_rendimiento AS diferenciaRendimiento, "
            + "porcentaje_rendimiento AS porcentajeRendimiento "
            + "FROM vista_control_obra WHERE codigo_cotizacion = :codigo", nativeQuery = true)
    Optional<ControlObraView> buscarControlDesdeVista(@Param("codigo") String codigo);
}
