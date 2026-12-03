package com.igmas.demo.service.impl;

import com.igmas.demo.dto.response.AuditoriaResponseDTO;
import com.igmas.demo.mapper.AuditoriaMapper;
import com.igmas.demo.model.Auditoria;
import com.igmas.demo.repository.AuditoriaRepository;
import com.igmas.demo.service.AuditoriaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AuditoriaServiceImpl implements AuditoriaService {
    private final AuditoriaRepository auditoriaRepository;
    private final AuditoriaMapper auditoriaMapper;

    @Override
    public List<AuditoriaResponseDTO> listar() {
        return auditoriaRepository.findAll().stream().map(auditoriaMapper::toResponse).toList();
    }

    @Override
    public AuditoriaResponseDTO buscarPorId(Long id) {
        Auditoria entidad = auditoriaRepository.findById(id).orElseThrow(() -> new RuntimeException("No se encontro Auditoria con id: " + id));
        return auditoriaMapper.toResponse(entidad);
    }
}
