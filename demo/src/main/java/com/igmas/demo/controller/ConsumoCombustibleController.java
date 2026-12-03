package com.igmas.demo.controller;

import com.igmas.demo.dto.request.ConsumoCombustibleRequestDTO;
import com.igmas.demo.dto.response.ConsumoCombustibleResponseDTO;
import com.igmas.demo.service.impl.ConsumoCombustibleServiceImpl;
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
@RequestMapping("/api/consumo-combustible")
@RequiredArgsConstructor
public class ConsumoCombustibleController {

    private final ConsumoCombustibleServiceImpl consumoCombustibleService;

    @Operation(summary = "Crear consumo de combustible", description = "Permite registrar un nuevo consumo de combustible en el sistema")
    @PostMapping
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Consumo de combustible creado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos invalidos o body mal estructurado", content = @Content)
    })
    public ResponseEntity<ConsumoCombustibleResponseDTO> guardar(@Valid @RequestBody ConsumoCombustibleRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(consumoCombustibleService.guardar(dto));
    }

    @Operation(summary = "Actualizar consumo de combustible", description = "Permite actualizar un consumo de combustible existente mediante su ID")
    @PutMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Consumo de combustible actualizado correctamente"),
            @ApiResponse(responseCode = "404", description = "Consumo de combustible no encontrado", content = @Content),
            @ApiResponse(responseCode = "400", description = "Datos invalidos", content = @Content)
    })
    public ResponseEntity<ConsumoCombustibleResponseDTO> actualizar(@Valid @RequestBody ConsumoCombustibleRequestDTO dto, @PathVariable Long id) {
        return ResponseEntity.ok().body(consumoCombustibleService.actualizar(id, dto));
    }

    @Operation(summary = "Listar consumo de combustibles", description = "Obtiene todos los consumo de combustibles registrados en el sistema")
    @GetMapping
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista obtenida correctamente")
    })
    public ResponseEntity<List<ConsumoCombustibleResponseDTO>> listarTodos() {
        return ResponseEntity.ok().body(consumoCombustibleService.listar());
    }

    @Operation(summary = "Buscar consumo de combustible por ID", description = "Obtiene la informacion de un consumo de combustible mediante su ID")
    @GetMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Consumo de combustible encontrado"),
            @ApiResponse(responseCode = "404", description = "Consumo de combustible no encontrado", content = @Content)
    })
    public ResponseEntity<ConsumoCombustibleResponseDTO> buscarId(@PathVariable Long id) {
        return ResponseEntity.ok().body(consumoCombustibleService.buscarPorId(id));
    }

    @Operation(summary = "Eliminar consumo de combustible", description = "Permite eliminar un consumo de combustible mediante su ID")
    @DeleteMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Consumo de combustible eliminado correctamente"),
            @ApiResponse(responseCode = "404", description = "Consumo de combustible no encontrado", content = @Content)
    })
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        consumoCombustibleService.eliminar(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
