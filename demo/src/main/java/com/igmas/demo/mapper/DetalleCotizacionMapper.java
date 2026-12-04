package com.igmas.demo.mapper;

import com.igmas.demo.dto.request.DetalleCotizacionRequestDTO;
import com.igmas.demo.dto.response.DetalleCotizacionResponseDTO;
import com.igmas.demo.model.CatalogoPrecio;
import com.igmas.demo.model.Cotizacion;
import com.igmas.demo.model.DetalleCotizacion;
import org.springframework.stereotype.Component;

@Component
public class DetalleCotizacionMapper {

    public DetalleCotizacion toEntity(
            DetalleCotizacionRequestDTO request,
            Cotizacion cotizacion,
            CatalogoPrecio catalogoPrecio
    ) {
        DetalleCotizacion detalle = new DetalleCotizacion();

        detalle.setIdCotizacion(cotizacion);
        detalle.setIdCatalogo(catalogoPrecio);
        detalle.setCantidad(request.cantidad());
        detalle.setPrecioUnitario(catalogoPrecio.getPrecioUnitario());
        detalle.setVidaUtilMetros(catalogoPrecio.getVidaUtilMetros());
        detalle.setTipoCalculo(request.tipoCalculo());

        return detalle;
    }

    public DetalleCotizacionResponseDTO toResponse(
            DetalleCotizacion detalle
    ) {
        return new DetalleCotizacionResponseDTO(
                detalle.getId(),
                detalle.getIdCotizacion().getId(),
                detalle.getIdCatalogo().getId(),
                detalle.getCantidad(),
                detalle.getPrecioUnitario(),
                detalle.getVidaUtilMetros(),
                detalle.getTipoCalculo()
        );
    }
}
