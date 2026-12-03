package com.igmas.demo.service.impl;

import com.igmas.demo.dto.response.HistorialPrecioResponseDTO;
import com.igmas.demo.mapper.HistorialPrecioMapper;
import com.igmas.demo.model.HistorialPrecio;
import com.igmas.demo.repository.HistorialPrecioRepository;
import com.igmas.demo.service.HistorialPrecioService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class HistorialPrecioServiceImpl implements HistorialPrecioService {
    private final HistorialPrecioRepository historialPrecioRepository;
    private final HistorialPrecioMapper historialPrecioMapper;

    @Override
    public List<HistorialPrecioResponseDTO> listar() {
        return historialPrecioRepository.findAll().stream().map(historialPrecioMapper::toResponse).toList();
    }

    @Override
    public HistorialPrecioResponseDTO buscarPorId(Long id) {
        HistorialPrecio entidad = historialPrecioRepository.findById(id).orElseThrow(() -> new RuntimeException("No se encontro HistorialPrecio con id: " + id));
        return historialPrecioMapper.toResponse(entidad);
    }
}
