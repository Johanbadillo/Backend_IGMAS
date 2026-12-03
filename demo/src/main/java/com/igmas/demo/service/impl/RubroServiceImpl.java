package com.igmas.demo.service.impl;

import com.igmas.demo.dto.request.RubroRequestDTO;
import com.igmas.demo.dto.response.RubroResponseDTO;
import com.igmas.demo.mapper.RubroMapper;
import com.igmas.demo.model.Rubro;
import com.igmas.demo.repository.RubroRepository;
import com.igmas.demo.service.RubroService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class RubroServiceImpl implements RubroService {

    private final RubroRepository rubroRepository;
    private final RubroMapper rubroMapper;

    @Override
    public RubroResponseDTO guardar(RubroRequestDTO request) {
        Rubro entidad = rubroMapper.toEntity(request);
        return rubroMapper.toResponse(rubroRepository.save(entidad));
    }

    @Override
    @Transactional(readOnly = true)
    public List<RubroResponseDTO> listar() {
        return rubroRepository.findAll().stream().map(rubroMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public RubroResponseDTO buscarPorId(Long id) {
        return rubroMapper.toResponse(buscarEntidad(id));
    }

    @Override
    public RubroResponseDTO actualizar(Long id, RubroRequestDTO request) {
        Rubro entidad = buscarEntidad(id);
        entidad.setNombre(request.nombre());
        entidad.setOrden(request.orden());
        return rubroMapper.toResponse(rubroRepository.save(entidad));
    }

    @Override
    public void eliminar(Long id) {
        rubroRepository.delete(buscarEntidad(id));
    }

    private Rubro buscarEntidad(Long id) {
        return rubroRepository.findById(id).orElseThrow(() ->
                new RuntimeException("No se encontro Rubro con id: " + id));
    }
}
