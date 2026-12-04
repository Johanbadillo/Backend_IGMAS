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
    private final EstadoObraServiceImpl estadoObraService;

    @Override
    public EjecucionObraResponseDTO guardar(EjecucionObraRequestDTO r) {
        Cotizacion cotizacion = buscarCotizacion(r.idCotizacion());
        EjecucionObra guardada = repository.save(mapper.toEntity(r, cotizacion));
        estadoObraService.sincronizar(cotizacion.getIdObra().getId());
        return mapper.toResponse(guardada);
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
        Long obraAnterior = e.getIdCotizacion().getIdObra().getId();
        e.setIdCotizacion(buscarCotizacion(r.idCotizacion()));
        e.setDiasReales(r.diasReales());
        e.setMetrosReales(r.metrosReales());
        e.setFechaEjecucion(r.fechaEjecucion());
        e.setObservacion(r.observacion());
        EjecucionObra actualizada = repository.save(e);
        estadoObraService.sincronizar(obraAnterior);
        estadoObraService.sincronizar(actualizada.getIdCotizacion().getIdObra().getId());
        return mapper.toResponse(actualizada);
    }

    @Override
    public void eliminar(Long id) {
        EjecucionObra ejecucion = buscarEntidad(id);
        Long idObra = ejecucion.getIdCotizacion().getIdObra().getId();
        repository.delete(ejecucion);
        estadoObraService.sincronizar(idObra);
    }

    private EjecucionObra buscarEntidad(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("No se encontro EjecucionObra con id: " + id));
    }

    private Cotizacion buscarCotizacion(Long id) {
        return cotizacionRepository.findById(id).orElseThrow(() -> new RuntimeException("No se encontro Cotizacion con id: " + id));
    }
}
