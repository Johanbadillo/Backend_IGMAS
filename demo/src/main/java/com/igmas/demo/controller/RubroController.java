package com.igmas.demo.controller;

import com.igmas.demo.dto.request.RubroRequestDTO;
import com.igmas.demo.dto.response.RubroResponseDTO;
import com.igmas.demo.service.impl.RubroServiceImpl;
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
@RequestMapping("/api/rubro")
@RequiredArgsConstructor
public class RubroController {

    private final RubroServiceImpl rubroService;

    @Operation(summary = "Crear rubro", description = "Permite registrar un nuevo rubro en el sistema")
    @PostMapping
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Rubro creado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos invalidos o body mal estructurado", content = @Content)
    })
    public ResponseEntity<RubroResponseDTO> guardar(@Valid @RequestBody RubroRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(rubroService.guardar(dto));
    }

    @Operation(summary = "Actualizar rubro", description = "Permite actualizar un rubro existente mediante su ID")
    @PutMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Rubro actualizado correctamente"),
            @ApiResponse(responseCode = "404", description = "Rubro no encontrado", content = @Content),
            @ApiResponse(responseCode = "400", description = "Datos invalidos", content = @Content)
    })
    public ResponseEntity<RubroResponseDTO> actualizar(@Valid @RequestBody RubroRequestDTO dto, @PathVariable Long id) {
        return ResponseEntity.ok().body(rubroService.actualizar(id, dto));
    }

    @Operation(summary = "Listar rubros", description = "Obtiene todos los rubros registrados en el sistema")
    @GetMapping
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista obtenida correctamente")
    })
    public ResponseEntity<List<RubroResponseDTO>> listarTodos() {
        return ResponseEntity.ok().body(rubroService.listar());
    }

    @Operation(summary = "Buscar rubro por ID", description = "Obtiene la informacion de un rubro mediante su ID")
    @GetMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Rubro encontrado"),
            @ApiResponse(responseCode = "404", description = "Rubro no encontrado", content = @Content)
    })
    public ResponseEntity<RubroResponseDTO> buscarId(@PathVariable Long id) {
        return ResponseEntity.ok().body(rubroService.buscarPorId(id));
    }

    @Operation(summary = "Eliminar rubro", description = "Permite eliminar un rubro mediante su ID")
    @DeleteMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Rubro eliminado correctamente"),
            @ApiResponse(responseCode = "404", description = "Rubro no encontrado", content = @Content)
    })
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        rubroService.eliminar(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
