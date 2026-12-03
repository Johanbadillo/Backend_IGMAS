package com.igmas.demo.mapper;

import com.igmas.demo.dto.request.ParametroRequestDTO;
import com.igmas.demo.dto.response.ParametroResponseDTO;
import com.igmas.demo.model.Parametro;
import org.springframework.stereotype.Component;

@Component
public class ParametroMapper {

    public Parametro toEntity(ParametroRequestDTO request) {
        Parametro parametro = new Parametro();

        parametro.setCodigo(request.codigo());
        parametro.setNombre(request.nombre());
        parametro.setValor(request.valor());
        parametro.setDescripcion(request.descripcion());

        return parametro;
    }

    public ParametroResponseDTO toResponse(Parametro parametro) {
        return new ParametroResponseDTO(
                parametro.getId(),
                parametro.getCodigo(),
                parametro.getNombre(),
                parametro.getValor(),
                parametro.getDescripcion()
        );
    }
}