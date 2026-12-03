package com.igmas.demo.controller;

import com.igmas.demo.dto.request.ObraRequestDTO;
import com.igmas.demo.dto.response.ObraResponseDTO;
import com.igmas.demo.service.impl.ObraServiceImpl;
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
@RequestMapping("/api/obra")
@RequiredArgsConstructor
public class ObraController {

    private final ObraServiceImpl obraService;

    @Operation(summary = "Crear obra", description = "Permite registrar un nuevo obra en el sistema")
    @PostMapping
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Obra creado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos invalidos o body mal estructurado", content = @Content)
    })
    public ResponseEntity<ObraResponseDTO> guardar(@Valid @RequestBody ObraRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(obraService.guardar(dto));
    }

    @Operation(summary = "Actualizar obra", description = "Permite actualizar un obra existente mediante su ID")
    @PutMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Obra actualizado correctamente"),
            @ApiResponse(responseCode = "404", description = "Obra no encontrado", content = @Content),
            @ApiResponse(responseCode = "400", description = "Datos invalidos", content = @Content)
    })
    public ResponseEntity<ObraResponseDTO> actualizar(@Valid @RequestBody ObraRequestDTO dto, @PathVariable Long id) {
        return ResponseEntity.ok().body(obraService.actualizar(id, dto));
    }

    @Operation(summary = "Listar obras", description = "Obtiene todos los obras registrados en el sistema")
    @GetMapping
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista obtenida correctamente")
    })
    public ResponseEntity<List<ObraResponseDTO>> listarTodos() {
        return ResponseEntity.ok().body(obraService.listar());
    }

    @Operation(summary = "Buscar obra por ID", description = "Obtiene la informacion de un obra mediante su ID")
    @GetMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Obra encontrado"),
            @ApiResponse(responseCode = "404", description = "Obra no encontrado", content = @Content)
    })
    public ResponseEntity<ObraResponseDTO> buscarId(@PathVariable Long id) {
        return ResponseEntity.ok().body(obraService.buscarPorId(id));
    }

    @Operation(summary = "Eliminar obra", description = "Permite eliminar un obra mediante su ID")
    @DeleteMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Obra eliminado correctamente"),
            @ApiResponse(responseCode = "404", description = "Obra no encontrado", content = @Content)
    })
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        obraService.eliminar(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
