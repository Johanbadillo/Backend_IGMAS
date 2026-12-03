package com.igmas.demo.controller;

import com.igmas.demo.dto.response.HistorialPrecioResponseDTO;
import com.igmas.demo.service.impl.HistorialPrecioServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/historial-precio")
@RequiredArgsConstructor
public class HistorialPrecioController {

    private final HistorialPrecioServiceImpl historialPrecioService;

    @Operation(summary = "Listar historial de precios", description = "Obtiene los registros de historial de precios")
    @GetMapping
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista obtenida correctamente")
    })
    public ResponseEntity<List<HistorialPrecioResponseDTO>> listarTodos() {
        return ResponseEntity.ok().body(historialPrecioService.listar());
    }

    @Operation(summary = "Buscar historial de precios por ID", description = "Obtiene un registro de historial de precios mediante su ID")
    @GetMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Registro encontrado"),
            @ApiResponse(responseCode = "404", description = "Registro no encontrado", content = @Content)
    })
    public ResponseEntity<HistorialPrecioResponseDTO> buscarId(@PathVariable Long id) {
        return ResponseEntity.ok().body(historialPrecioService.buscarPorId(id));
    }
}
