package com.igmas.demo.service;

import com.igmas.demo.dto.request.DetalleCotizacionRequestDTO;
import com.igmas.demo.dto.response.DetalleCotizacionResponseDTO;

import java.util.List;

public interface DetalleCotizacionService {
    DetalleCotizacionResponseDTO guardar(DetalleCotizacionRequestDTO request);

    List<DetalleCotizacionResponseDTO> listar();

    DetalleCotizacionResponseDTO buscarPorId(Long id);

    DetalleCotizacionResponseDTO actualizar(Long id, DetalleCotizacionRequestDTO request);

    void eliminar(Long id);
}
