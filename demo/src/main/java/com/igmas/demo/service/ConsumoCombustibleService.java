package com.igmas.demo.service;

import com.igmas.demo.dto.request.ConsumoCombustibleRequestDTO;
import com.igmas.demo.dto.response.ConsumoCombustibleResponseDTO;

import java.util.List;

public interface ConsumoCombustibleService {
    ConsumoCombustibleResponseDTO guardar(ConsumoCombustibleRequestDTO request);

    List<ConsumoCombustibleResponseDTO> listar();

    ConsumoCombustibleResponseDTO buscarPorId(Long id);

    ConsumoCombustibleResponseDTO actualizar(Long id, ConsumoCombustibleRequestDTO request);

    void eliminar(Long id);
}
