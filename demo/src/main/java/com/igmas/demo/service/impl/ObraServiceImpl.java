package com.igmas.demo.service.impl;

import com.igmas.demo.dto.request.ObraRequestDTO;
import com.igmas.demo.dto.response.ObraResponseDTO;
import com.igmas.demo.mapper.ObraMapper;
import com.igmas.demo.model.*;
import com.igmas.demo.repository.*;
import com.igmas.demo.service.ObraService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ObraServiceImpl implements ObraService {
    private final ObraRepository obraRepository;
    private final TipoProyectoRepository tipoProyectoRepository;
    private final ConsumoCombustibleRepository consumoCombustibleRepository;
    private final ObraMapper obraMapper;
    private final EstadoObraServiceImpl estadoObraService;

    @Override
    public ObraResponseDTO guardar(ObraRequestDTO request) {
        Obra guardada = obraRepository.save(obraMapper.toEntity(request,
                buscarTipo(request.idTipoProyecto()), buscarConsumo(request.idConsumoCombustible())));
        return obraMapper.toResponse(estadoObraService.sincronizar(guardada.getId()));
    }

    @Override
    public List<ObraResponseDTO> listar() {
        return obraRepository.findAll().stream()
                .map(obra -> estadoObraService.sincronizar(obra.getId()))
                .map(obraMapper::toResponse)
                .toList();
    }

    @Override
    public ObraResponseDTO buscarPorId(Long id) {
        return obraMapper.toResponse(estadoObraService.sincronizar(id));
    }

    @Override
    public ObraResponseDTO actualizar(Long id, ObraRequestDTO request) {
        Obra o = buscarEntidad(id);
        o.setNombre(request.nombre());
        o.setIdTipoProyecto(buscarTipo(request.idTipoProyecto()));
        o.setIdConsumoCombustible(buscarConsumo(request.idConsumoCombustible()));
        o.setMetrosPlaneados(request.metrosPlaneados());
        o.setDiasPlaneados(request.diasPlaneados());
        o.setEstado(request.estado());
        Obra actualizada = obraRepository.save(o);
        return obraMapper.toResponse(estadoObraService.sincronizar(id));
    }

    @Override
    public void eliminar(Long id) {
        obraRepository.delete(buscarEntidad(id));
    }

    private Obra buscarEntidad(Long id) {
        return obraRepository.findById(id).orElseThrow(() -> new RuntimeException("No se encontro Obra con id: " + id));
    }

    private TipoProyecto buscarTipo(Long id) {
        return tipoProyectoRepository.findById(id).orElseThrow(() -> new RuntimeException("No se encontro TipoProyecto con id: " + id));
    }

    private ConsumoCombustible buscarConsumo(Long id) {
        return consumoCombustibleRepository.findById(id).orElseThrow(() -> new RuntimeException("No se encontro ConsumoCombustible con id: " + id));
    }
}
