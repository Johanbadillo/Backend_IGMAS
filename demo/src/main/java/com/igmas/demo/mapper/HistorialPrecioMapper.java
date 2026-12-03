package com.igmas.demo.mapper;

import com.igmas.demo.dto.response.HistorialPrecioResponseDTO;
import com.igmas.demo.model.HistorialPrecio;
import org.springframework.stereotype.Component;

@Component
public class HistorialPrecioMapper {

    public HistorialPrecioResponseDTO toResponse(
            HistorialPrecio historialPrecio
    ) {
        return new HistorialPrecioResponseDTO(
                historialPrecio.getId(),
                historialPrecio.getIdCatalogo().getId(),
                historialPrecio.getPrecioAnterior(),
                historialPrecio.getPrecioNuevo(),
                historialPrecio.getFechaCambio(),
                historialPrecio.getUsuario()
        );
    }
}