package com.igmas.demo.service;

import com.igmas.demo.dto.response.AuditoriaResponseDTO;

import java.util.List;

public interface AuditoriaService {
    List<AuditoriaResponseDTO> listar();

    AuditoriaResponseDTO buscarPorId(Long id);
}
