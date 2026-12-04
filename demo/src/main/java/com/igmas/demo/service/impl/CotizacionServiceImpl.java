package com.igmas.demo.service.impl;

import com.igmas.demo.dto.request.CotizacionRequestDTO;
import com.igmas.demo.dto.response.CotizacionResponseDTO;
import com.igmas.demo.dto.response.CotizacionResumenResponseDTO;
import com.igmas.demo.dto.response.RubroResumenResponseDTO;
import com.igmas.demo.mapper.CotizacionMapper;
import com.igmas.demo.model.Cotizacion;
import com.igmas.demo.model.DetalleCotizacion;
import com.igmas.demo.model.EjecucionObra;
import com.igmas.demo.model.GastoReal;
import com.igmas.demo.model.Obra;
import com.igmas.demo.repository.CotizacionRepository;
import com.igmas.demo.repository.DetalleCotizacionRepository;
import com.igmas.demo.repository.EjecucionObraRepository;
import com.igmas.demo.repository.GastoRealRepository;
import com.igmas.demo.repository.ObraRepository;
import com.igmas.demo.repository.ParametroRepository;
import com.igmas.demo.service.CotizacionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Transactional
public class CotizacionServiceImpl implements CotizacionService {
    private static final BigDecimal CIEN = BigDecimal.valueOf(100);
    private static final BigDecimal CERO = BigDecimal.ZERO;

    private final CotizacionRepository cotizacionRepository;
    private final ObraRepository obraRepository;
    private final DetalleCotizacionRepository detalleRepository;
    private final GastoRealRepository gastoRealRepository;
    private final EjecucionObraRepository ejecucionObraRepository;
    private final ParametroRepository parametroRepository;
    private final CotizacionMapper cotizacionMapper;
    private final EstadoObraServiceImpl estadoObraService;
    private final com.igmas.demo.repository.ReporteRepository reporteRepository;

    @Override
    public CotizacionResponseDTO guardar(CotizacionRequestDTO r) {
        Cotizacion cotizacion = cotizacionRepository.save(cotizacionMapper.toEntity(r, buscarObra(r.idObra())));
        estadoObraService.sincronizar(r.idObra());
        return cotizacionMapper.toResponse(cotizacion);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CotizacionResponseDTO> listar() {
        return cotizacionRepository.findAll().stream().map(cotizacionMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CotizacionResponseDTO buscarPorId(Long id) {
        return cotizacionMapper.toResponse(buscarEntidad(id));
    }

    @Override
    @Transactional(readOnly = true)
    public CotizacionResumenResponseDTO resumen(Long id) {
        Cotizacion cotizacion = buscarEntidad(id);
        Obra obra = cotizacion.getIdObra();
        var vista = cotizacionRepository.buscarResumenDesdeVista(id)
                .orElseThrow(() -> new RuntimeException("No existe resumen SQL para la cotizacion: " + id));
        var rubroVistas = reporteRepository.buscarControlPorRubro(cotizacion.getCodigo());
        var control = cotizacionRepository.buscarControlDesdeVista(cotizacion.getCodigo());

        BigDecimal costosDirectos = dinero(vista.getCostosDirectos());
        BigDecimal gastoReal = rubroVistas.stream()
                .map(rubro -> valor(rubro.getValorReal()))
                .reduce(CERO, BigDecimal::add);
        BigDecimal administracionPorcentaje = parametro("ADMINISTRACION");
        BigDecimal imprevistosPorcentaje = parametro("IMPREVISTOS");
        BigDecimal utilidadPorcentaje = valor(obra.getIdTipoProyecto().getPorcentajeUtilidad());
        BigDecimal ivaPorcentaje = parametro("IVA");
        BigDecimal administracion = dinero(vista.getAdministracion());
        BigDecimal imprevistos = dinero(vista.getImprevistos());
        BigDecimal utilidad = dinero(vista.getUtilidad());
        BigDecimal iva = dinero(vista.getIva());
        BigDecimal totalCotizacion = dinero(vista.getTotalCotizacion());
        BigDecimal sobrecosto = control.map(item -> dinero(item.getSobrecosto()))
                .orElse(dinero(gastoReal.subtract(costosDirectos)));
        BigDecimal utilidadReal = control.map(item -> dinero(item.getUtilidadReal()))
                .orElse(dinero(utilidad.subtract(sobrecosto.subtract(imprevistos).max(CERO))));

        EjecucionObra ejecucion = ejecucionObraRepository.findByIdCotizacionId(id).orElse(null);
        BigDecimal metrosReales = ejecucion == null ? null : valor(ejecucion.getMetrosReales());
        BigDecimal diasReales = ejecucion == null ? null : valor(ejecucion.getDiasReales());
        BigDecimal rendimientoPlaneado = dinero(vista.getRendimientoPlaneado());
        BigDecimal rendimientoReal = control.map(item -> item.getRendimientoReal() == null ? null : dinero(item.getRendimientoReal()))
                .orElse(ejecucion == null ? null : dinero(divide(metrosReales, diasReales)));
        BigDecimal desviacionRendimiento = control.map(item -> item.getPorcentajeRendimiento() == null ? null : porcentaje(item.getPorcentajeRendimiento()))
                .orElse(rendimientoReal == null || rendimientoPlaneado.signum() == 0 ? null : porcentaje(rendimientoReal.divide(rendimientoPlaneado, 8, RoundingMode.HALF_UP).subtract(BigDecimal.ONE).multiply(CIEN)));

        List<RubroResumenResponseDTO> rubroResumen = rubroVistas.stream()
                .map(rubro -> new RubroResumenResponseDTO(
                        rubro.getRubro(), dinero(rubro.getValorPresupuestado()), dinero(rubro.getValorReal()),
                        dinero(rubro.getDiferencia()), porcentaje(rubro.getPorcentajeDiferencia()), rubro.getSemaforo()))
                .toList();

        return new CotizacionResumenResponseDTO(
                cotizacion.getId(),
                obra.getId(),
                cotizacion.getCodigo(),
                dinero(costosDirectos),
                porcentaje(administracionPorcentaje.multiply(CIEN)),
                dinero(administracion),
                porcentaje(imprevistosPorcentaje.multiply(CIEN)),
                dinero(imprevistos),
                porcentaje(utilidadPorcentaje.multiply(CIEN)),
                dinero(utilidad),
                porcentaje(ivaPorcentaje.multiply(CIEN)),
                dinero(iva),
                dinero(totalCotizacion),
                dinero(gastoReal),
                dinero(sobrecosto),
                dinero(utilidadReal),
                dinero(vista.getMetrosPlaneados()),
                dinero(vista.getDiasPlaneados()),
                dinero(rendimientoPlaneado),
                metrosReales == null ? null : dinero(metrosReales),
                diasReales == null ? null : dinero(diasReales),
                rendimientoReal == null ? null : dinero(rendimientoReal),
                desviacionRendimiento == null ? null : porcentaje(desviacionRendimiento),
                rubroResumen
        );
    }

    @Override
    public CotizacionResponseDTO actualizar(Long id, CotizacionRequestDTO r) {
        Cotizacion c = buscarEntidad(id);
        Long obraAnterior = c.getIdObra().getId();
        c.setIdObra(buscarObra(r.idObra()));
        c.setCodigo(r.codigo());
        c.setFecha(r.fecha());
        c.setEstado(r.estado());
        c.setObservacion(r.observacion());
        Cotizacion actualizada = cotizacionRepository.save(c);
        estadoObraService.sincronizar(obraAnterior);
        estadoObraService.sincronizar(r.idObra());
        return cotizacionMapper.toResponse(actualizada);
    }

    @Override
    public void eliminar(Long id) {
        Cotizacion cotizacion = buscarEntidad(id);
        Long idObra = cotizacion.getIdObra().getId();
        cotizacionRepository.delete(cotizacion);
        estadoObraService.sincronizar(idObra);
    }

    private BigDecimal subtotalDetalle(DetalleCotizacion detalle, Obra obra) {
        BigDecimal cantidad = valor(detalle.getCantidad());
        BigDecimal precio = detalle.getPrecioUnitario() == null
                ? valor(detalle.getIdCatalogo().getPrecioUnitario())
                : valor(detalle.getPrecioUnitario());
        return switch (detalle.getTipoCalculo()) {
            case DESGASTE -> {
                BigDecimal vidaUtil = detalle.getVidaUtilMetros() == null
                        ? valor(detalle.getIdCatalogo().getVidaUtilMetros())
                        : valor(detalle.getVidaUtilMetros());
                yield vidaUtil.signum() == 0 ? CERO : cantidad.divide(vidaUtil, 8, RoundingMode.HALF_UP).multiply(precio);
            }
            case COMBUSTIBLE -> cantidad.multiply(valor(obra.getIdConsumoCombustible().getGalonesPorMetro())).multiply(precio);
            case NORMAL -> cantidad.multiply(precio);
        };
    }

    private BigDecimal parametro(String codigo) {
        return parametroRepository.findAll().stream()
                .filter(item -> item.getCodigo().equalsIgnoreCase(codigo))
                .map(item -> valor(item.getValor()))
                .findFirst()
                .orElse(CERO);
    }

    private BigDecimal divide(BigDecimal numerator, BigDecimal denominator) {
        BigDecimal n = valor(numerator);
        BigDecimal d = valor(denominator);
        return d.signum() == 0 ? CERO : n.divide(d, 8, RoundingMode.HALF_UP);
    }

    private String semaforo(BigDecimal desviacion) {
        if (desviacion.compareTo(CERO) <= 0) return "VERDE";
        if (desviacion.compareTo(BigDecimal.TEN) <= 0) return "AMARILLO";
        return "ROJO";
    }

    private BigDecimal valor(BigDecimal value) {
        return value == null ? CERO : value;
    }

    private BigDecimal dinero(BigDecimal value) {
        return valor(value).setScale(2, RoundingMode.HALF_UP);
    }

    private BigDecimal porcentaje(BigDecimal value) {
        return valor(value).setScale(4, RoundingMode.HALF_UP);
    }

    private Cotizacion buscarEntidad(Long id) {
        return cotizacionRepository.findById(id).orElseThrow(() -> new RuntimeException("No se encontro Cotizacion con id: " + id));
    }

    private Obra buscarObra(Long id) {
        return obraRepository.findById(id).orElseThrow(() -> new RuntimeException("No se encontro Obra con id: " + id));
    }
}
