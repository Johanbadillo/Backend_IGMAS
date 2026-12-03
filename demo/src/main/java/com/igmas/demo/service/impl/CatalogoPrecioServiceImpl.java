package com.igmas.demo.service.impl;

import com.igmas.demo.dto.request.CatalogoPrecioRequestDTO;
import com.igmas.demo.dto.response.CatalogoPrecioResponseDTO;
import com.igmas.demo.mapper.CatalogoPrecioMapper;
import com.igmas.demo.model.CatalogoPrecio;
import com.igmas.demo.model.Rubro;
import com.igmas.demo.model.Unidad;
import com.igmas.demo.repository.CatalogoPrecioRepository;
import com.igmas.demo.repository.RubroRepository;
import com.igmas.demo.repository.UnidadRepository;
import com.igmas.demo.service.CatalogoPrecioService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CatalogoPrecioServiceImpl implements CatalogoPrecioService {
    private final CatalogoPrecioRepository catalogoPrecioRepository;
    private final RubroRepository rubroRepository;
    private final UnidadRepository unidadRepository;
    private final CatalogoPrecioMapper catalogoPrecioMapper;

    @Override
    public CatalogoPrecioResponseDTO guardar(CatalogoPrecioRequestDTO request) {
        return catalogoPrecioMapper.toResponse(catalogoPrecioRepository.save(
                catalogoPrecioMapper.toEntity(request, buscarRubro(request.idRubro()), buscarUnidad(request.idUnidad()))));
    }

    @Override
    @Transactional(readOnly = true)
    public List<CatalogoPrecioResponseDTO> listar() {
        return catalogoPrecioRepository.findAll().stream().map(catalogoPrecioMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CatalogoPrecioResponseDTO buscarPorId(Long id) {
        return catalogoPrecioMapper.toResponse(buscarEntidad(id));
    }

    @Override
    public CatalogoPrecioResponseDTO actualizar(Long id, CatalogoPrecioRequestDTO request) {
        CatalogoPrecio entidad = buscarEntidad(id);
        entidad.setNombre(request.nombre());
        entidad.setIdRubro(buscarRubro(request.idRubro()));
        entidad.setIdUnidad(buscarUnidad(request.idUnidad()));
        entidad.setPrecioUnitario(request.precioUnitario());
        entidad.setVidaUtilMetros(request.vidaUtilMetros());
        entidad.setActivo(request.activo());
        return catalogoPrecioMapper.toResponse(catalogoPrecioRepository.save(entidad));
    }

    @Override
    public void eliminar(Long id) {
        catalogoPrecioRepository.delete(buscarEntidad(id));
    }

    private CatalogoPrecio buscarEntidad(Long id) {
        return catalogoPrecioRepository.findById(id).orElseThrow(() -> new RuntimeException("No se encontro CatalogoPrecio con id: " + id));
    }

    private Rubro buscarRubro(Long id) {
        return rubroRepository.findById(id).orElseThrow(() -> new RuntimeException("No se encontro Rubro con id: " + id));
    }

    private Unidad buscarUnidad(Long id) {
        return unidadRepository.findById(id).orElseThrow(() -> new RuntimeException("No se encontro Unidad con id: " + id));
    }
}
