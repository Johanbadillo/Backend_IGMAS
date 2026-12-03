package com.igmas.demo.service;

import com.igmas.demo.dto.request.UnidadRequestDTO;
import com.igmas.demo.dto.response.UnidadResponseDTO;

import java.util.List;

public interface UnidadService {
    UnidadResponseDTO guardar(UnidadRequestDTO request);

    List<UnidadResponseDTO> listar();

    UnidadResponseDTO buscarPorId(Long id);

    UnidadResponseDTO actualizar(Long id, UnidadRequestDTO request);

    void eliminar(Long id);
}
