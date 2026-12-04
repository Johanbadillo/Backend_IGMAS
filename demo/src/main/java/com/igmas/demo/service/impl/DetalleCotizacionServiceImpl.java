package com.igmas.demo.service.impl;

import com.igmas.demo.dto.request.DetalleCotizacionRequestDTO;
import com.igmas.demo.dto.response.DetalleCotizacionResponseDTO;
import com.igmas.demo.mapper.DetalleCotizacionMapper;
import com.igmas.demo.model.*;
import com.igmas.demo.repository.*;
import com.igmas.demo.service.DetalleCotizacionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class DetalleCotizacionServiceImpl implements DetalleCotizacionService {
    private final DetalleCotizacionRepository detalleRepository;
    private final CotizacionRepository cotizacionRepository;
    private final CatalogoPrecioRepository catalogoRepository;
    private final DetalleCotizacionMapper mapper;

    @Override
    public DetalleCotizacionResponseDTO guardar(DetalleCotizacionRequestDTO r) {
        return mapper.toResponse(detalleRepository.save(mapper.toEntity(r, buscarCotizacion(r.idCotizacion()), buscarCatalogo(r.idCatalogo()))));
    }

    @Override
    @Transactional(readOnly = true)
    public List<DetalleCotizacionResponseDTO> listar() {
        return detalleRepository.findAll().stream().map(mapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public DetalleCotizacionResponseDTO buscarPorId(Long id) {
        return mapper.toResponse(buscarEntidad(id));
    }

    @Override
    public DetalleCotizacionResponseDTO actualizar(Long id, DetalleCotizacionRequestDTO r) {
        DetalleCotizacion d = buscarEntidad(id);
        d.setIdCotizacion(buscarCotizacion(r.idCotizacion()));
        CatalogoPrecio catalogo = buscarCatalogo(r.idCatalogo());
        d.setIdCatalogo(catalogo);
        d.setCantidad(r.cantidad());
        d.setPrecioUnitario(catalogo.getPrecioUnitario());
        d.setVidaUtilMetros(catalogo.getVidaUtilMetros());
        d.setTipoCalculo(r.tipoCalculo());
        return mapper.toResponse(detalleRepository.save(d));
    }

    @Override
    public void eliminar(Long id) {
        detalleRepository.delete(buscarEntidad(id));
    }

    private DetalleCotizacion buscarEntidad(Long id) {
        return detalleRepository.findById(id).orElseThrow(() -> new RuntimeException("No se encontro DetalleCotizacion con id: " + id));
    }

    private Cotizacion buscarCotizacion(Long id) {
        return cotizacionRepository.findById(id).orElseThrow(() -> new RuntimeException("No se encontro Cotizacion con id: " + id));
    }

    private CatalogoPrecio buscarCatalogo(Long id) {
        return catalogoRepository.findById(id).orElseThrow(() -> new RuntimeException("No se encontro CatalogoPrecio con id: " + id));
    }
}
