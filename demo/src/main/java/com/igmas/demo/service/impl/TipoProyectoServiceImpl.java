package com.igmas.demo.service.impl;

import com.igmas.demo.dto.request.TipoProyectoRequestDTO;
import com.igmas.demo.dto.response.TipoProyectoResponseDTO;
import com.igmas.demo.mapper.TipoProyectoMapper;
import com.igmas.demo.model.TipoProyecto;
import com.igmas.demo.repository.TipoProyectoRepository;
import com.igmas.demo.service.TipoProyectoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class TipoProyectoServiceImpl implements TipoProyectoService {

    private final TipoProyectoRepository tipoProyectoRepository;
    private final TipoProyectoMapper tipoProyectoMapper;

    @Override
    public TipoProyectoResponseDTO guardar(TipoProyectoRequestDTO request) {
        TipoProyecto entidad = tipoProyectoMapper.toEntity(request);
        return tipoProyectoMapper.toResponse(tipoProyectoRepository.save(entidad));
    }

    @Override
    @Transactional(readOnly = true)
    public List<TipoProyectoResponseDTO> listar() {
        return tipoProyectoRepository.findAll().stream().map(tipoProyectoMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public TipoProyectoResponseDTO buscarPorId(Long id) {
        return tipoProyectoMapper.toResponse(buscarEntidad(id));
    }

    @Override
    public TipoProyectoResponseDTO actualizar(Long id, TipoProyectoRequestDTO request) {
        TipoProyecto entidad = buscarEntidad(id);
        entidad.setNombre(request.nombre());
        entidad.setPorcentajeUtilidad(request.porcentajeUtilidad());
        entidad.setActivo(request.activo());
        return tipoProyectoMapper.toResponse(tipoProyectoRepository.save(entidad));
    }

    @Override
    public void eliminar(Long id) {
        tipoProyectoRepository.delete(buscarEntidad(id));
    }

    private TipoProyecto buscarEntidad(Long id) {
        return tipoProyectoRepository.findById(id).orElseThrow(() ->
                new RuntimeException("No se encontro TipoProyecto con id: " + id));
    }
}
