package com.igmas.demo.controller;

import com.igmas.demo.dto.request.ParametroRequestDTO;
import com.igmas.demo.dto.response.ParametroResponseDTO;
import com.igmas.demo.service.impl.ParametroServiceImpl;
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
@RequestMapping("/api/parametro")
@RequiredArgsConstructor
public class ParametroController {

    private final ParametroServiceImpl parametroService;

    @Operation(summary = "Crear parametro", description = "Permite registrar un nuevo parametro en el sistema")
    @PostMapping
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Parametro creado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos invalidos o body mal estructurado", content = @Content)
    })
    public ResponseEntity<ParametroResponseDTO> guardar(@Valid @RequestBody ParametroRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(parametroService.guardar(dto));
    }

    @Operation(summary = "Actualizar parametro", description = "Permite actualizar un parametro existente mediante su ID")
    @PutMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Parametro actualizado correctamente"),
            @ApiResponse(responseCode = "404", description = "Parametro no encontrado", content = @Content),
            @ApiResponse(responseCode = "400", description = "Datos invalidos", content = @Content)
    })
    public ResponseEntity<ParametroResponseDTO> actualizar(@Valid @RequestBody ParametroRequestDTO dto, @PathVariable Long id) {
        return ResponseEntity.ok().body(parametroService.actualizar(id, dto));
    }

    @Operation(summary = "Listar parametros", description = "Obtiene todos los parametros registrados en el sistema")
    @GetMapping
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista obtenida correctamente")
    })
    public ResponseEntity<List<ParametroResponseDTO>> listarTodos() {
        return ResponseEntity.ok().body(parametroService.listar());
    }

    @Operation(summary = "Buscar parametro por ID", description = "Obtiene la informacion de un parametro mediante su ID")
    @GetMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Parametro encontrado"),
            @ApiResponse(responseCode = "404", description = "Parametro no encontrado", content = @Content)
    })
    public ResponseEntity<ParametroResponseDTO> buscarId(@PathVariable Long id) {
        return ResponseEntity.ok().body(parametroService.buscarPorId(id));
    }

    @Operation(summary = "Eliminar parametro", description = "Permite eliminar un parametro mediante su ID")
    @DeleteMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Parametro eliminado correctamente"),
            @ApiResponse(responseCode = "404", description = "Parametro no encontrado", content = @Content)
    })
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        parametroService.eliminar(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
