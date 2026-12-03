package com.igmas.demo.mapper;

import com.igmas.demo.dto.request.TipoProyectoRequestDTO;
import com.igmas.demo.dto.response.TipoProyectoResponseDTO;
import com.igmas.demo.model.TipoProyecto;
import org.springframework.stereotype.Component;

@Component
public class TipoProyectoMapper {

    public TipoProyecto toEntity(TipoProyectoRequestDTO request) {
        TipoProyecto tipoProyecto = new TipoProyecto();

        tipoProyecto.setNombre(request.nombre());
        tipoProyecto.setPorcentajeUtilidad(request.porcentajeUtilidad());
        tipoProyecto.setActivo(request.activo());

        return tipoProyecto;
    }

    public TipoProyectoResponseDTO toResponse(TipoProyecto tipoProyecto) {
        return new TipoProyectoResponseDTO(
                tipoProyecto.getId(),
                tipoProyecto.getNombre(),
                tipoProyecto.getPorcentajeUtilidad(),
                tipoProyecto.getActivo()
        );
    }
}