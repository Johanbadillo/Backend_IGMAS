package com.igmas.demo.controller;

import com.igmas.demo.dto.request.TipoProyectoRequestDTO;
import com.igmas.demo.dto.response.TipoProyectoResponseDTO;
import com.igmas.demo.service.impl.TipoProyectoServiceImpl;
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
@RequestMapping("/api/tipo-proyecto")
@RequiredArgsConstructor
public class TipoProyectoController {

    private final TipoProyectoServiceImpl tipoProyectoService;

    @Operation(summary = "Crear tipo de proyecto", description = "Permite registrar un nuevo tipo de proyecto en el sistema")
    @PostMapping
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Tipo de proyecto creado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos invalidos o body mal estructurado", content = @Content)
    })
    public ResponseEntity<TipoProyectoResponseDTO> guardar(@Valid @RequestBody TipoProyectoRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(tipoProyectoService.guardar(dto));
    }

    @Operation(summary = "Actualizar tipo de proyecto", description = "Permite actualizar un tipo de proyecto existente mediante su ID")
    @PutMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tipo de proyecto actualizado correctamente"),
            @ApiResponse(responseCode = "404", description = "Tipo de proyecto no encontrado", content = @Content),
            @ApiResponse(responseCode = "400", description = "Datos invalidos", content = @Content)
    })
    public ResponseEntity<TipoProyectoResponseDTO> actualizar(@Valid @RequestBody TipoProyectoRequestDTO dto, @PathVariable Long id) {
        return ResponseEntity.ok().body(tipoProyectoService.actualizar(id, dto));
    }

    @Operation(summary = "Listar tipo de proyectos", description = "Obtiene todos los tipo de proyectos registrados en el sistema")
    @GetMapping
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista obtenida correctamente")
    })
    public ResponseEntity<List<TipoProyectoResponseDTO>> listarTodos() {
        return ResponseEntity.ok().body(tipoProyectoService.listar());
    }

    @Operation(summary = "Buscar tipo de proyecto por ID", description = "Obtiene la informacion de un tipo de proyecto mediante su ID")
    @GetMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tipo de proyecto encontrado"),
            @ApiResponse(responseCode = "404", description = "Tipo de proyecto no encontrado", content = @Content)
    })
    public ResponseEntity<TipoProyectoResponseDTO> buscarId(@PathVariable Long id) {
        return ResponseEntity.ok().body(tipoProyectoService.buscarPorId(id));
    }

    @Operation(summary = "Eliminar tipo de proyecto", description = "Permite eliminar un tipo de proyecto mediante su ID")
    @DeleteMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Tipo de proyecto eliminado correctamente"),
            @ApiResponse(responseCode = "404", description = "Tipo de proyecto no encontrado", content = @Content)
    })
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        tipoProyectoService.eliminar(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
