package com.igmas.demo.mapper;

import com.igmas.demo.dto.request.RubroRequestDTO;
import com.igmas.demo.dto.response.RubroResponseDTO;
import com.igmas.demo.model.Rubro;
import org.springframework.stereotype.Component;

@Component
public class RubroMapper {

    public Rubro toEntity(RubroRequestDTO request) {
        Rubro rubro = new Rubro();

        rubro.setNombre(request.nombre());
        rubro.setOrden(request.orden());

        return rubro;
    }

    public RubroResponseDTO toResponse(Rubro rubro) {
        return new RubroResponseDTO(
                rubro.getId(),
                rubro.getNombre(),
                rubro.getOrden()
        );
    }
}