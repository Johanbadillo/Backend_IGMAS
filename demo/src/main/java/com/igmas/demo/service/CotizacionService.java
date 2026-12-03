package com.igmas.demo.service;

import com.igmas.demo.dto.request.CotizacionRequestDTO;
import com.igmas.demo.dto.response.CotizacionResponseDTO;

import java.util.List;

public interface CotizacionService {
    CotizacionResponseDTO guardar(CotizacionRequestDTO request);

    List<CotizacionResponseDTO> listar();

    CotizacionResponseDTO buscarPorId(Long id);

    CotizacionResponseDTO actualizar(Long id, CotizacionRequestDTO request);

    void eliminar(Long id);
}
