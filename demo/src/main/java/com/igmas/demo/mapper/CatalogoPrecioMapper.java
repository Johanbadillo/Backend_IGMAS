package com.igmas.demo.mapper;

import com.igmas.demo.dto.request.CatalogoPrecioRequestDTO;
import com.igmas.demo.dto.response.CatalogoPrecioResponseDTO;
import com.igmas.demo.model.CatalogoPrecio;
import com.igmas.demo.model.Rubro;
import com.igmas.demo.model.Unidad;
import org.springframework.stereotype.Component;

@Component
public class CatalogoPrecioMapper {

    public CatalogoPrecio toEntity(
            CatalogoPrecioRequestDTO request,
            Rubro rubro,
            Unidad unidad
    ) {
        CatalogoPrecio catalogoPrecio = new CatalogoPrecio();

        catalogoPrecio.setNombre(request.nombre());
        catalogoPrecio.setIdRubro(rubro);
        catalogoPrecio.setIdUnidad(unidad);
        catalogoPrecio.setPrecioUnitario(request.precioUnitario());
        catalogoPrecio.setVidaUtilMetros(request.vidaUtilMetros());
        catalogoPrecio.setActivo(request.activo());

        return catalogoPrecio;
    }

    public CatalogoPrecioResponseDTO toResponse(
            CatalogoPrecio catalogoPrecio
    ) {
        return new CatalogoPrecioResponseDTO(
                catalogoPrecio.getId(),
                catalogoPrecio.getNombre(),
                catalogoPrecio.getIdRubro().getId(),
                catalogoPrecio.getIdUnidad().getId(),
                catalogoPrecio.getPrecioUnitario(),
                catalogoPrecio.getVidaUtilMetros(),
                catalogoPrecio.getActivo()
        );
    }
}