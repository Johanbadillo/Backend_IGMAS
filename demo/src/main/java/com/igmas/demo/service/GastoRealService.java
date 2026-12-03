package com.igmas.demo.service;

import com.igmas.demo.dto.request.GastoRealRequestDTO;
import com.igmas.demo.dto.response.GastoRealResponseDTO;

import java.util.List;

public interface GastoRealService {
    GastoRealResponseDTO guardar(GastoRealRequestDTO request);

    List<GastoRealResponseDTO> listar();

    GastoRealResponseDTO buscarPorId(Long id);

    GastoRealResponseDTO actualizar(Long id, GastoRealRequestDTO request);

    void eliminar(Long id);
}
