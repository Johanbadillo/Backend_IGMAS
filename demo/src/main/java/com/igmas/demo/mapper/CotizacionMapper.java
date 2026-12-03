package com.igmas.demo.mapper;

import com.igmas.demo.dto.request.CotizacionRequestDTO;
import com.igmas.demo.dto.response.CotizacionResponseDTO;
import com.igmas.demo.model.Cotizacion;
import com.igmas.demo.model.Obra;
import org.springframework.stereotype.Component;

@Component
public class CotizacionMapper {

    public Cotizacion toEntity(
            CotizacionRequestDTO request,
            Obra obra
    ) {
        Cotizacion cotizacion = new Cotizacion();

        cotizacion.setIdObra(obra);
        cotizacion.setCodigo(request.codigo());
        cotizacion.setFecha(request.fecha());
        cotizacion.setEstado(request.estado());
        cotizacion.setObservacion(request.observacion());

        return cotizacion;
    }

    public CotizacionResponseDTO toResponse(Cotizacion cotizacion) {
        return new CotizacionResponseDTO(
                cotizacion.getId(),
                cotizacion.getIdObra().getId(),
                cotizacion.getCodigo(),
                cotizacion.getFecha(),
                cotizacion.getEstado(),
                cotizacion.getObservacion()
        );
    }
}