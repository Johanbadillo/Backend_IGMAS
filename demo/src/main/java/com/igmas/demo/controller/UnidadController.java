package com.igmas.demo.controller;

import com.igmas.demo.dto.request.UnidadRequestDTO;
import com.igmas.demo.dto.response.UnidadResponseDTO;
import com.igmas.demo.service.impl.UnidadServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/unidad")
@RequiredArgsConstructor
public class UnidadController {

    private final UnidadServiceImpl unidadService;

    @Operation(summary = "Crear unidad", description = "Permite registrar un nuevo unidad en el sistema")
    @PostMapping
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Unidad creado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos invalidos o body mal estructurado", content = @Content)
    })
    public ResponseEntity<UnidadResponseDTO> guardar(@Valid @RequestBody UnidadRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(unidadService.guardar(dto));
    }

    @Operation(summary = "Actualizar unidad", description = "Permite actualizar un unidad existente mediante su ID")
    @PutMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Unidad actualizado correctamente"),
            @ApiResponse(responseCode = "404", description = "Unidad no encontrado", content = @Content),
            @ApiResponse(responseCode = "400", description = "Datos invalidos", content = @Content)
    })
    public ResponseEntity<UnidadResponseDTO> actualizar(@Valid @RequestBody UnidadRequestDTO dto, @PathVariable Long id) {
        return ResponseEntity.ok().body(unidadService.actualizar(id, dto));
    }

    @Operation(summary = "Listar unidads", description = "Obtiene todos los unidads registrados en el sistema")
    @GetMapping
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista obtenida correctamente")
    })
    public ResponseEntity<List<UnidadResponseDTO>> listarTodos() {
        return ResponseEntity.ok().body(unidadService.listar());
    }

    @Operation(summary = "Buscar unidad por ID", description = "Obtiene la informacion de un unidad mediante su ID")
    @GetMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Unidad encontrado"),
            @ApiResponse(responseCode = "404", description = "Unidad no encontrado", content = @Content)
    })
    public ResponseEntity<UnidadResponseDTO> buscarId(@PathVariable Long id) {
        return ResponseEntity.ok().body(unidadService.buscarPorId(id));
    }

    @Operation(summary = "Eliminar unidad", description = "Permite eliminar un unidad mediante su ID")
    @DeleteMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Unidad eliminado correctamente"),
            @ApiResponse(responseCode = "404", description = "Unidad no encontrado", content = @Content)
    })
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        unidadService.eliminar(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
