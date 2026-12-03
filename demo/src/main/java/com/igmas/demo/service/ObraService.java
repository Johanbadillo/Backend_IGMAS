package com.igmas.demo.service;

import com.igmas.demo.dto.request.ObraRequestDTO;
import com.igmas.demo.dto.response.ObraResponseDTO;

import java.util.List;

public interface ObraService {
    ObraResponseDTO guardar(ObraRequestDTO request);

    List<ObraResponseDTO> listar();

    ObraResponseDTO buscarPorId(Long id);

    ObraResponseDTO actualizar(Long id, ObraRequestDTO request);

    void eliminar(Long id);
}
