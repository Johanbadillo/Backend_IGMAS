package com.igmas.demo.service;

import com.igmas.demo.dto.request.ParametroRequestDTO;
import com.igmas.demo.dto.response.ParametroResponseDTO;

import java.util.List;

public interface ParametroService {
    ParametroResponseDTO guardar(ParametroRequestDTO request);

    List<ParametroResponseDTO> listar();

    ParametroResponseDTO buscarPorId(Long id);

    ParametroResponseDTO actualizar(Long id, ParametroRequestDTO request);

    void eliminar(Long id);
}
