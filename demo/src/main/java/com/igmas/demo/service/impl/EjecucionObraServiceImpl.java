package com.igmas.demo.service.impl;

import com.igmas.demo.dto.request.EjecucionObraRequestDTO;
import com.igmas.demo.dto.response.EjecucionObraResponseDTO;
import com.igmas.demo.mapper.EjecucionObraMapper;
import com.igmas.demo.model.*;
import com.igmas.demo.repository.*;
import com.igmas.demo.service.EjecucionObraService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class EjecucionObraServiceImpl implements EjecucionObraService {
    private final EjecucionObraRepository repository;
    private final CotizacionRepository cotizacionRepository;
    private final EjecucionObraMapper mapper;

    @Override
    public EjecucionObraResponseDTO guardar(EjecucionObraRequestDTO r) {
        return mapper.toResponse(repository.save(mapper.toEntity(r, buscarCotizacion(r.idCotizacion()))));
    }

    @Override
    @Transactional(readOnly = true)
    public List<EjecucionObraResponseDTO> listar() {
        return repository.findAll().stream().map(mapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public EjecucionObraResponseDTO buscarPorId(Long id) {
        return mapper.toResponse(buscarEntidad(id));
    }

    @Override
    public EjecucionObraResponseDTO actualizar(Long id, EjecucionObraRequestDTO r) {
        EjecucionObra e = buscarEntidad(id);
        e.setIdCotizacion(buscarCotizacion(r.idCotizacion()));
        e.setDiasReales(r.diasReales());
        e.setMetrosReales(r.metrosReales());
        e.setFechaEjecucion(r.fechaEjecucion());
        e.setObservacion(r.observacion());
        return mapper.toResponse(repository.save(e));
    }

    @Override
    public void eliminar(Long id) {
        repository.delete(buscarEntidad(id));
    }

    private EjecucionObra buscarEntidad(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("No se encontro EjecucionObra con id: " + id));
    }

    private Cotizacion buscarCotizacion(Long id) {
        return cotizacionRepository.findById(id).orElseThrow(() -> new RuntimeException("No se encontro Cotizacion con id: " + id));
    }
}
