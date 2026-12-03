package com.igmas.demo.mapper;

import com.igmas.demo.dto.response.AuditoriaResponseDTO;
import com.igmas.demo.model.Auditoria;
import org.springframework.stereotype.Component;

@Component
public class AuditoriaMapper {

    public AuditoriaResponseDTO toResponse(Auditoria auditoria) {
        return new AuditoriaResponseDTO(
                auditoria.getId(),
                auditoria.getTablaAfectada(),
                auditoria.getOperacion(),
                auditoria.getIdRegistro(),
                auditoria.getFecha(),
                auditoria.getUsuario(),
                auditoria.getValorAnterior(),
                auditoria.getValorNuevo()
        );
    }
}