package com.igmas.demo.mapper;

import com.igmas.demo.dto.request.GastoRealRequestDTO;
import com.igmas.demo.dto.response.GastoRealResponseDTO;
import com.igmas.demo.model.Cotizacion;
import com.igmas.demo.model.GastoReal;
import com.igmas.demo.model.Rubro;
import org.springframework.stereotype.Component;

@Component
public class GastoRealMapper {

    public GastoReal toEntity(
            GastoRealRequestDTO request,
            Cotizacion cotizacion,
            Rubro rubro
    ) {
        GastoReal gastoReal = new GastoReal();

        gastoReal.setIdCotizacion(cotizacion);
        gastoReal.setIdRubro(rubro);
        gastoReal.setValorReal(request.valorReal());
        gastoReal.setObservacion(request.observacion());

        return gastoReal;
    }

    public GastoRealResponseDTO toResponse(
            GastoReal gastoReal
    ) {
        return new GastoRealResponseDTO(
                gastoReal.getId(),
                gastoReal.getIdCotizacion().getId(),
                gastoReal.getIdRubro().getId(),
                gastoReal.getValorReal(),
                gastoReal.getObservacion()
        );
    }
}