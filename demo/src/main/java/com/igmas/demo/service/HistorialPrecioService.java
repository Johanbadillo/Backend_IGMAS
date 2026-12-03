package com.igmas.demo.service;

import com.igmas.demo.dto.response.HistorialPrecioResponseDTO;

import java.util.List;

public interface HistorialPrecioService {
    List<HistorialPrecioResponseDTO> listar();

    HistorialPrecioResponseDTO buscarPorId(Long id);
}
