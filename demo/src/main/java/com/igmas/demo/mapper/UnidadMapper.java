package com.igmas.demo.mapper;

import com.igmas.demo.dto.request.UnidadRequestDTO;
import com.igmas.demo.dto.response.UnidadResponseDTO;
import com.igmas.demo.model.Unidad;
import org.springframework.stereotype.Component;

@Component
public class UnidadMapper {

    public Unidad toEntity(UnidadRequestDTO request) {
        Unidad unidad = new Unidad();

        unidad.setNombre(request.nombre());

        return unidad;
    }

    public UnidadResponseDTO toResponse(Unidad unidad) {
        return new UnidadResponseDTO(
                unidad.getId(),
                unidad.getNombre()
        );
    }
}