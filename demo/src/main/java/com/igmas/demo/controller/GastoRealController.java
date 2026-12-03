package com.igmas.demo.controller;

import com.igmas.demo.dto.request.GastoRealRequestDTO;
import com.igmas.demo.dto.response.GastoRealResponseDTO;
import com.igmas.demo.service.impl.GastoRealServiceImpl;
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
@RequestMapping("/api/gasto-real")
@RequiredArgsConstructor
public class GastoRealController {

    private final GastoRealServiceImpl gastoRealService;

    @Operation(summary = "Crear gasto real", description = "Permite registrar un nuevo gasto real en el sistema")
    @PostMapping
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Gasto real creado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos invalidos o body mal estructurado", content = @Content)
    })
    public ResponseEntity<GastoRealResponseDTO> guardar(@Valid @RequestBody GastoRealRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(gastoRealService.guardar(dto));
    }

    @Operation(summary = "Actualizar gasto real", description = "Permite actualizar un gasto real existente mediante su ID")
    @PutMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Gasto real actualizado correctamente"),
            @ApiResponse(responseCode = "404", description = "Gasto real no encontrado", content = @Content),
            @ApiResponse(responseCode = "400", description = "Datos invalidos", content = @Content)
    })
    public ResponseEntity<GastoRealResponseDTO> actualizar(@Valid @RequestBody GastoRealRequestDTO dto, @PathVariable Long id) {
        return ResponseEntity.ok().body(gastoRealService.actualizar(id, dto));
    }

    @Operation(summary = "Listar gasto reals", description = "Obtiene todos los gasto reals registrados en el sistema")
    @GetMapping
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista obtenida correctamente")
    })
    public ResponseEntity<List<GastoRealResponseDTO>> listarTodos() {
        return ResponseEntity.ok().body(gastoRealService.listar());
    }

    @Operation(summary = "Buscar gasto real por ID", description = "Obtiene la informacion de un gasto real mediante su ID")
    @GetMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Gasto real encontrado"),
            @ApiResponse(responseCode = "404", description = "Gasto real no encontrado", content = @Content)
    })
    public ResponseEntity<GastoRealResponseDTO> buscarId(@PathVariable Long id) {
        return ResponseEntity.ok().body(gastoRealService.buscarPorId(id));
    }

    @Operation(summary = "Eliminar gasto real", description = "Permite eliminar un gasto real mediante su ID")
    @DeleteMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Gasto real eliminado correctamente"),
            @ApiResponse(responseCode = "404", description = "Gasto real no encontrado", content = @Content)
    })
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        gastoRealService.eliminar(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
