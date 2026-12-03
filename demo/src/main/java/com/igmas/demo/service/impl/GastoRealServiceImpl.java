package com.igmas.demo.service.impl;

import com.igmas.demo.dto.request.GastoRealRequestDTO;
import com.igmas.demo.dto.response.GastoRealResponseDTO;
import com.igmas.demo.mapper.GastoRealMapper;
import com.igmas.demo.model.*;
import com.igmas.demo.repository.*;
import com.igmas.demo.service.GastoRealService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class GastoRealServiceImpl implements GastoRealService {
    private final GastoRealRepository repository;
    private final CotizacionRepository cotizacionRepository;
    private final RubroRepository rubroRepository;
    private final GastoRealMapper mapper;

    @Override
    public GastoRealResponseDTO guardar(GastoRealRequestDTO r) {
        return mapper.toResponse(repository.save(mapper.toEntity(r, buscarCotizacion(r.idCotizacion()), buscarRubro(r.idRubro()))));
    }

    @Override
    @Transactional(readOnly = true)
    public List<GastoRealResponseDTO> listar() {
        return repository.findAll().stream().map(mapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public GastoRealResponseDTO buscarPorId(Long id) {
        return mapper.toResponse(buscarEntidad(id));
    }

    @Override
    public GastoRealResponseDTO actualizar(Long id, GastoRealRequestDTO r) {
        GastoReal g = buscarEntidad(id);
        g.setIdCotizacion(buscarCotizacion(r.idCotizacion()));
        g.setIdRubro(buscarRubro(r.idRubro()));
        g.setValorReal(r.valorReal());
        g.setObservacion(r.observacion());
        return mapper.toResponse(repository.save(g));
    }

    @Override
    public void eliminar(Long id) {
        repository.delete(buscarEntidad(id));
    }

    private GastoReal buscarEntidad(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("No se encontro GastoReal con id: " + id));
    }

    private Cotizacion buscarCotizacion(Long id) {
        return cotizacionRepository.findById(id).orElseThrow(() -> new RuntimeException("No se encontro Cotizacion con id: " + id));
    }

    private Rubro buscarRubro(Long id) {
        return rubroRepository.findById(id).orElseThrow(() -> new RuntimeException("No se encontro Rubro con id: " + id));
    }
}
