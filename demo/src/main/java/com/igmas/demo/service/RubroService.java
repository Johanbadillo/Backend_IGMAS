package com.igmas.demo.service;

import com.igmas.demo.dto.request.RubroRequestDTO;
import com.igmas.demo.dto.response.RubroResponseDTO;

import java.util.List;

public interface RubroService {
    RubroResponseDTO guardar(RubroRequestDTO request);

    List<RubroResponseDTO> listar();

    RubroResponseDTO buscarPorId(Long id);

    RubroResponseDTO actualizar(Long id, RubroRequestDTO request);

    void eliminar(Long id);
}
