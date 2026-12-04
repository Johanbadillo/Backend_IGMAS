package com.igmas.demo.service.impl;

import com.igmas.demo.enums.EstadoCotizacion;
import com.igmas.demo.enums.EstadoObra;
import com.igmas.demo.model.Cotizacion;
import com.igmas.demo.model.EjecucionObra;
import com.igmas.demo.model.Obra;
import com.igmas.demo.repository.CotizacionRepository;
import com.igmas.demo.repository.EjecucionObraRepository;
import com.igmas.demo.repository.ObraRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class EstadoObraServiceImpl {
    private final ObraRepository obraRepository;
    private final CotizacionRepository cotizacionRepository;
    private final EjecucionObraRepository ejecucionRepository;

    /**
     * La obra no necesita un estado adicional en ejecucion_obra.
     * Su estado general se deriva de sus cotizaciones no canceladas.
     */
    public Obra sincronizar(Long idObra) {
        Obra obra = obraRepository.findById(idObra)
                .orElseThrow(() -> new RuntimeException("No se encontro Obra con id: " + idObra));
        List<Cotizacion> activas = cotizacionRepository.findByIdObraId(idObra).stream()
                .filter(cotizacion -> cotizacion.getEstado() != EstadoCotizacion.CANCELADA)
                .toList();

        EstadoObra estado;
        if (activas.isEmpty()) {
            estado = EstadoObra.BORRADOR;
        } else if (activas.stream().allMatch(cotizacion -> estaCompleta(cotizacion, obra))) {
            estado = EstadoObra.CERRADA;
        } else if (activas.stream().anyMatch(cotizacion -> ejecucionRepository
                .findByIdCotizacionId(cotizacion.getId()).isPresent())) {
            estado = EstadoObra.EN_EJECUCION;
        } else if (activas.stream().anyMatch(cotizacion -> cotizacion.getEstado() == EstadoCotizacion.APROBADA)) {
            estado = EstadoObra.COTIZADA;
        } else {
            estado = EstadoObra.BORRADOR;
        }

        obra.setEstado(estado);
        return obraRepository.save(obra);
    }

    private boolean estaCompleta(Cotizacion cotizacion, Obra obra) {
        return ejecucionRepository.findByIdCotizacionId(cotizacion.getId())
                .map(EjecucionObra::getMetrosReales)
                .filter(metros -> metros != null)
                .map(metros -> metros.compareTo(valor(obra.getMetrosPlaneados())) >= 0)
                .orElse(false)
                && ejecucionRepository.findByIdCotizacionId(cotizacion.getId())
                .map(EjecucionObra::getDiasReales)
                .map(dias -> dias != null && dias.compareTo(BigDecimal.ZERO) > 0)
                .orElse(false);
    }

    private BigDecimal valor(BigDecimal value) {
        return value == null ? BigDecimal.ZERO : value;
    }
}
