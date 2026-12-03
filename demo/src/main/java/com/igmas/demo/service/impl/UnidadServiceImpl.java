package com.igmas.demo.service.impl;

import com.igmas.demo.dto.request.UnidadRequestDTO;
import com.igmas.demo.dto.response.UnidadResponseDTO;
import com.igmas.demo.mapper.UnidadMapper;
import com.igmas.demo.model.Unidad;
import com.igmas.demo.repository.UnidadRepository;
import com.igmas.demo.service.UnidadService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class UnidadServiceImpl implements UnidadService {

    private final UnidadRepository unidadRepository;
    private final UnidadMapper unidadMapper;

    @Override
    public UnidadResponseDTO guardar(UnidadRequestDTO request) {
        Unidad entidad = unidadMapper.toEntity(request);
        return unidadMapper.toResponse(unidadRepository.save(entidad));
    }

    @Override
    @Transactional(readOnly = true)
    public List<UnidadResponseDTO> listar() {
        return unidadRepository.findAll().stream().map(unidadMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public UnidadResponseDTO buscarPorId(Long id) {
        return unidadMapper.toResponse(buscarEntidad(id));
    }

    @Override
    public UnidadResponseDTO actualizar(Long id, UnidadRequestDTO request) {
        Unidad entidad = buscarEntidad(id);
        entidad.setNombre(request.nombre());
        return unidadMapper.toResponse(unidadRepository.save(entidad));
    }

    @Override
    public void eliminar(Long id) {
        unidadRepository.delete(buscarEntidad(id));
    }

    private Unidad buscarEntidad(Long id) {
        return unidadRepository.findById(id).orElseThrow(() ->
                new RuntimeException("No se encontro Unidad con id: " + id));
    }
}
