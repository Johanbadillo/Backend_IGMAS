package com.igmas.demo.controller;

import com.igmas.demo.dto.response.AuditoriaResponseDTO;
import com.igmas.demo.service.impl.AuditoriaServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auditoria")
@RequiredArgsConstructor
public class AuditoriaController {

    private final AuditoriaServiceImpl auditoriaService;

    @Operation(summary = "Listar auditoria", description = "Obtiene los registros de auditoria")
    @GetMapping
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista obtenida correctamente")
    })
    public ResponseEntity<List<AuditoriaResponseDTO>> listarTodos() {
        return ResponseEntity.ok().body(auditoriaService.listar());
    }

    @Operation(summary = "Buscar auditoria por ID", description = "Obtiene un registro de auditoria mediante su ID")
    @GetMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Registro encontrado"),
            @ApiResponse(responseCode = "404", description = "Registro no encontrado", content = @Content)
    })
    public ResponseEntity<AuditoriaResponseDTO> buscarId(@PathVariable Long id) {
        return ResponseEntity.ok().body(auditoriaService.buscarPorId(id));
    }
}
