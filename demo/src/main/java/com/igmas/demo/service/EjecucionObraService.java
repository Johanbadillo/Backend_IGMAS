package com.igmas.demo.service;

import com.igmas.demo.dto.request.EjecucionObraRequestDTO;
import com.igmas.demo.dto.response.EjecucionObraResponseDTO;

import java.util.List;

public interface EjecucionObraService {
    EjecucionObraResponseDTO guardar(EjecucionObraRequestDTO request);

    List<EjecucionObraResponseDTO> listar();

    EjecucionObraResponseDTO buscarPorId(Long id);

    EjecucionObraResponseDTO actualizar(Long id, EjecucionObraRequestDTO request);

    void eliminar(Long id);
}
