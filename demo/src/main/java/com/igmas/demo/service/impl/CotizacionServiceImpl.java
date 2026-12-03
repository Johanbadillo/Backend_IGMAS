package com.igmas.demo.service.impl;

import com.igmas.demo.dto.request.CotizacionRequestDTO;
import com.igmas.demo.dto.response.CotizacionResponseDTO;
import com.igmas.demo.mapper.CotizacionMapper;
import com.igmas.demo.model.Cotizacion;
import com.igmas.demo.model.Obra;
import com.igmas.demo.repository.CotizacionRepository;
import com.igmas.demo.repository.ObraRepository;
import com.igmas.demo.service.CotizacionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CotizacionServiceImpl implements CotizacionService {
    private final CotizacionRepository cotizacionRepository;
    private final ObraRepository obraRepository;
    private final CotizacionMapper cotizacionMapper;

    @Override
    public CotizacionResponseDTO guardar(CotizacionRequestDTO r) {
        return cotizacionMapper.toResponse(cotizacionRepository.save(cotizacionMapper.toEntity(r, buscarObra(r.idObra()))));
    }

    @Override
    @Transactional(readOnly = true)
    public List<CotizacionResponseDTO> listar() {
        return cotizacionRepository.findAll().stream().map(cotizacionMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CotizacionResponseDTO buscarPorId(Long id) {
        return cotizacionMapper.toResponse(buscarEntidad(id));
    }

    @Override
    public CotizacionResponseDTO actualizar(Long id, CotizacionRequestDTO r) {
        Cotizacion c = buscarEntidad(id);
        c.setIdObra(buscarObra(r.idObra()));
        c.setCodigo(r.codigo());
        c.setFecha(r.fecha());
        c.setEstado(r.estado());
        c.setObservacion(r.observacion());
        return cotizacionMapper.toResponse(cotizacionRepository.save(c));
    }

    @Override
    public void eliminar(Long id) {
        cotizacionRepository.delete(buscarEntidad(id));
    }

    private Cotizacion buscarEntidad(Long id) {
        return cotizacionRepository.findById(id).orElseThrow(() -> new RuntimeException("No se encontro Cotizacion con id: " + id));
    }

    private Obra buscarObra(Long id) {
        return obraRepository.findById(id).orElseThrow(() -> new RuntimeException("No se encontro Obra con id: " + id));
    }
}
