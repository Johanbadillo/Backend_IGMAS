package com.igmas.demo.mapper;

import com.igmas.demo.dto.request.ObraRequestDTO;
import com.igmas.demo.dto.response.ObraResponseDTO;
import com.igmas.demo.model.ConsumoCombustible;
import com.igmas.demo.model.Obra;
import com.igmas.demo.model.TipoProyecto;
import org.springframework.stereotype.Component;

@Component
public class ObraMapper {

    public Obra toEntity(
            ObraRequestDTO request,
            TipoProyecto tipoProyecto,
            ConsumoCombustible consumoCombustible
    ) {
        Obra obra = new Obra();

        obra.setNombre(request.nombre());
        obra.setIdTipoProyecto(tipoProyecto);
        obra.setIdConsumoCombustible(consumoCombustible);
        obra.setMetrosPlaneados(request.metrosPlaneados());
        obra.setDiasPlaneados(request.diasPlaneados());
        obra.setEstado(request.estado());

        return obra;
    }

    public ObraResponseDTO toResponse(Obra obra) {
        return new ObraResponseDTO(
                obra.getId(),
                obra.getNombre(),
                obra.getIdTipoProyecto().getId(),
                obra.getIdConsumoCombustible().getId(),
                obra.getMetrosPlaneados(),
                obra.getDiasPlaneados(),
                obra.getEstado()
        );
    }
}