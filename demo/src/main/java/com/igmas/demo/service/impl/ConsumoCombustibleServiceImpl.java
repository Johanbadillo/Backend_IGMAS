package com.igmas.demo.service.impl;

import com.igmas.demo.dto.request.ConsumoCombustibleRequestDTO;
import com.igmas.demo.dto.response.ConsumoCombustibleResponseDTO;
import com.igmas.demo.mapper.ConsumoCombustibleMapper;
import com.igmas.demo.model.ConsumoCombustible;
import com.igmas.demo.repository.ConsumoCombustibleRepository;
import com.igmas.demo.service.ConsumoCombustibleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ConsumoCombustibleServiceImpl implements ConsumoCombustibleService {

    private final ConsumoCombustibleRepository consumoCombustibleRepository;
    private final ConsumoCombustibleMapper consumoCombustibleMapper;

    @Override
    public ConsumoCombustibleResponseDTO guardar(ConsumoCombustibleRequestDTO request) {
        ConsumoCombustible entidad = consumoCombustibleMapper.toEntity(request);
        return consumoCombustibleMapper.toResponse(consumoCombustibleRepository.save(entidad));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ConsumoCombustibleResponseDTO> listar() {
        return consumoCombustibleRepository.findAll().stream().map(consumoCombustibleMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ConsumoCombustibleResponseDTO buscarPorId(Long id) {
        return consumoCombustibleMapper.toResponse(buscarEntidad(id));
    }

    @Override
    public ConsumoCombustibleResponseDTO actualizar(Long id, ConsumoCombustibleRequestDTO request) {
        ConsumoCombustible entidad = buscarEntidad(id);
        entidad.setDiametroPulgadas(request.diametroPulgadas());
        entidad.setGalonesPorMetro(request.galonesPorMetro());
        return consumoCombustibleMapper.toResponse(consumoCombustibleRepository.save(entidad));
    }

    @Override
    public void eliminar(Long id) {
        consumoCombustibleRepository.delete(buscarEntidad(id));
    }

    private ConsumoCombustible buscarEntidad(Long id) {
        return consumoCombustibleRepository.findById(id).orElseThrow(() ->
                new RuntimeException("No se encontro ConsumoCombustible con id: " + id));
    }
}
