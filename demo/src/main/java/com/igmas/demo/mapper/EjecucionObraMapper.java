package com.igmas.demo.mapper;

import com.igmas.demo.dto.request.EjecucionObraRequestDTO;
import com.igmas.demo.dto.response.EjecucionObraResponseDTO;
import com.igmas.demo.model.Cotizacion;
import com.igmas.demo.model.EjecucionObra;
import org.springframework.stereotype.Component;

@Component
public class EjecucionObraMapper {

    public EjecucionObra toEntity(
            EjecucionObraRequestDTO request,
            Cotizacion cotizacion
    ) {
        EjecucionObra ejecucion = new EjecucionObra();

        ejecucion.setIdCotizacion(cotizacion);
        ejecucion.setDiasReales(request.diasReales());
        ejecucion.setMetrosReales(request.metrosReales());
        ejecucion.setFechaEjecucion(request.fechaEjecucion());
        ejecucion.setObservacion(request.observacion());

        return ejecucion;
    }

    public EjecucionObraResponseDTO toResponse(
            EjecucionObra ejecucion
    ) {
        return new EjecucionObraResponseDTO(
                ejecucion.getId(),
                ejecucion.getIdCotizacion().getId(),
                ejecucion.getDiasReales(),
                ejecucion.getMetrosReales(),
                ejecucion.getFechaEjecucion(),
                ejecucion.getObservacion()
        );
    }
}