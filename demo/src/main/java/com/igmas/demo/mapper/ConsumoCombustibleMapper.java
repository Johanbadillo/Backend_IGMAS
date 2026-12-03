package com.igmas.demo.mapper;

import com.igmas.demo.dto.request.ConsumoCombustibleRequestDTO;
import com.igmas.demo.dto.response.ConsumoCombustibleResponseDTO;
import com.igmas.demo.model.ConsumoCombustible;
import org.springframework.stereotype.Component;

@Component
public class ConsumoCombustibleMapper {

    public ConsumoCombustible toEntity(ConsumoCombustibleRequestDTO request) {
        ConsumoCombustible consumo = new ConsumoCombustible();

        consumo.setDiametroPulgadas(request.diametroPulgadas());
        consumo.setGalonesPorMetro(request.galonesPorMetro());

        return consumo;
    }

    public ConsumoCombustibleResponseDTO toResponse(
            ConsumoCombustible consumo
    ) {
        return new ConsumoCombustibleResponseDTO(
                consumo.getId(),
                consumo.getDiametroPulgadas(),
                consumo.getGalonesPorMetro()
        );
    }
}