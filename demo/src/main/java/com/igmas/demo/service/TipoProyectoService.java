package com.igmas.demo.service;

import com.igmas.demo.dto.request.TipoProyectoRequestDTO;
import com.igmas.demo.dto.response.TipoProyectoResponseDTO;

import java.util.List;

public interface TipoProyectoService {
    TipoProyectoResponseDTO guardar(TipoProyectoRequestDTO request);

    List<TipoProyectoResponseDTO> listar();

    TipoProyectoResponseDTO buscarPorId(Long id);

    TipoProyectoResponseDTO actualizar(Long id, TipoProyectoRequestDTO request);

    void eliminar(Long id);
}
