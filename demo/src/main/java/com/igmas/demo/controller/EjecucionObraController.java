package com.igmas.demo.controller;

import com.igmas.demo.dto.request.EjecucionObraRequestDTO;
import com.igmas.demo.dto.response.EjecucionObraResponseDTO;
import com.igmas.demo.service.impl.EjecucionObraServiceImpl;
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
@RequestMapping("/api/ejecucion-obra")
@RequiredArgsConstructor
public class EjecucionObraController {

    private final EjecucionObraServiceImpl ejecucionObraService;

    @Operation(summary = "Crear ejecucion de obra", description = "Permite registrar un nuevo ejecucion de obra en el sistema")
    @PostMapping
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Ejecucion de obra creado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos invalidos o body mal estructurado", content = @Content)
    })
    public ResponseEntity<EjecucionObraResponseDTO> guardar(@Valid @RequestBody EjecucionObraRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ejecucionObraService.guardar(dto));
    }

    @Operation(summary = "Actualizar ejecucion de obra", description = "Permite actualizar un ejecucion de obra existente mediante su ID")
    @PutMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Ejecucion de obra actualizado correctamente"),
            @ApiResponse(responseCode = "404", description = "Ejecucion de obra no encontrado", content = @Content),
            @ApiResponse(responseCode = "400", description = "Datos invalidos", content = @Content)
    })
    public ResponseEntity<EjecucionObraResponseDTO> actualizar(@Valid @RequestBody EjecucionObraRequestDTO dto, @PathVariable Long id) {
        return ResponseEntity.ok().body(ejecucionObraService.actualizar(id, dto));
    }

    @Operation(summary = "Listar ejecucion de obras", description = "Obtiene todos los ejecucion de obras registrados en el sistema")
    @GetMapping
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista obtenida correctamente")
    })
    public ResponseEntity<List<EjecucionObraResponseDTO>> listarTodos() {
        return ResponseEntity.ok().body(ejecucionObraService.listar());
    }

    @Operation(summary = "Buscar ejecucion de obra por ID", description = "Obtiene la informacion de un ejecucion de obra mediante su ID")
    @GetMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Ejecucion de obra encontrado"),
            @ApiResponse(responseCode = "404", description = "Ejecucion de obra no encontrado", content = @Content)
    })
    public ResponseEntity<EjecucionObraResponseDTO> buscarId(@PathVariable Long id) {
        return ResponseEntity.ok().body(ejecucionObraService.buscarPorId(id));
    }

    @Operation(summary = "Eliminar ejecucion de obra", description = "Permite eliminar un ejecucion de obra mediante su ID")
    @DeleteMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Ejecucion de obra eliminado correctamente"),
            @ApiResponse(responseCode = "404", description = "Ejecucion de obra no encontrado", content = @Content)
    })
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        ejecucionObraService.eliminar(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
