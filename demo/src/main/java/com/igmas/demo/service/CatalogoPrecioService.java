package com.igmas.demo.service;

import com.igmas.demo.dto.request.CatalogoPrecioRequestDTO;
import com.igmas.demo.dto.response.CatalogoPrecioResponseDTO;

import java.util.List;

public interface CatalogoPrecioService {
    CatalogoPrecioResponseDTO guardar(CatalogoPrecioRequestDTO request);

    List<CatalogoPrecioResponseDTO> listar();

    CatalogoPrecioResponseDTO buscarPorId(Long id);

    CatalogoPrecioResponseDTO actualizar(Long id, CatalogoPrecioRequestDTO request);

    void eliminar(Long id);
}
