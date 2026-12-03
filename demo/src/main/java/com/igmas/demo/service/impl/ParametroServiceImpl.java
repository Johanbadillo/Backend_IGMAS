package com.igmas.demo.service.impl;

import com.igmas.demo.dto.request.ParametroRequestDTO;
import com.igmas.demo.dto.response.ParametroResponseDTO;
import com.igmas.demo.mapper.ParametroMapper;
import com.igmas.demo.model.Parametro;
import com.igmas.demo.repository.ParametroRepository;
import com.igmas.demo.service.ParametroService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ParametroServiceImpl implements ParametroService {

    private final ParametroRepository parametroRepository;
    private final ParametroMapper parametroMapper;

    @Override
    public ParametroResponseDTO guardar(ParametroRequestDTO request) {
        Parametro entidad = parametroMapper.toEntity(request);
        return parametroMapper.toResponse(parametroRepository.save(entidad));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ParametroResponseDTO> listar() {
        return parametroRepository.findAll().stream().map(parametroMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ParametroResponseDTO buscarPorId(Long id) {
        return parametroMapper.toResponse(buscarEntidad(id));
    }

    @Override
    public ParametroResponseDTO actualizar(Long id, ParametroRequestDTO request) {
        Parametro entidad = buscarEntidad(id);
        entidad.setCodigo(request.codigo());
        entidad.setNombre(request.nombre());
        entidad.setValor(request.valor());
        entidad.setDescripcion(request.descripcion());
        return parametroMapper.toResponse(parametroRepository.save(entidad));
    }

    @Override
    public void eliminar(Long id) {
        parametroRepository.delete(buscarEntidad(id));
    }

    private Parametro buscarEntidad(Long id) {
        return parametroRepository.findById(id).orElseThrow(() ->
                new RuntimeException("No se encontro Parametro con id: " + id));
    }
}
