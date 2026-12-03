package com.igmas.demo.controller;

import com.igmas.demo.dto.request.CatalogoPrecioRequestDTO;
import com.igmas.demo.dto.response.CatalogoPrecioResponseDTO;
import com.igmas.demo.service.impl.CatalogoPrecioServiceImpl;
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
@RequestMapping("/api/catalogo-precio")
@RequiredArgsConstructor
public class CatalogoPrecioController {

    private final CatalogoPrecioServiceImpl catalogoPrecioService;

    @Operation(summary = "Crear elemento del catalogo de precios", description = "Permite registrar un nuevo elemento del catalogo de precios en el sistema")
    @PostMapping
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Elemento del catalogo de precios creado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos invalidos o body mal estructurado", content = @Content)
    })
    public ResponseEntity<CatalogoPrecioResponseDTO> guardar(@Valid @RequestBody CatalogoPrecioRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(catalogoPrecioService.guardar(dto));
    }

    @Operation(summary = "Actualizar elemento del catalogo de precios", description = "Permite actualizar un elemento del catalogo de precios existente mediante su ID")
    @PutMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Elemento del catalogo de precios actualizado correctamente"),
            @ApiResponse(responseCode = "404", description = "Elemento del catalogo de precios no encontrado", content = @Content),
            @ApiResponse(responseCode = "400", description = "Datos invalidos", content = @Content)
    })
    public ResponseEntity<CatalogoPrecioResponseDTO> actualizar(@Valid @RequestBody CatalogoPrecioRequestDTO dto, @PathVariable Long id) {
        return ResponseEntity.ok().body(catalogoPrecioService.actualizar(id, dto));
    }

    @Operation(summary = "Listar elemento del catalogo de precios", description = "Obtiene todos los elemento del catalogo de precios registrados en el sistema")
    @GetMapping
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista obtenida correctamente")
    })
    public ResponseEntity<List<CatalogoPrecioResponseDTO>> listarTodos() {
        return ResponseEntity.ok().body(catalogoPrecioService.listar());
    }

    @Operation(summary = "Buscar elemento del catalogo de precios por ID", description = "Obtiene la informacion de un elemento del catalogo de precios mediante su ID")
    @GetMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Elemento del catalogo de precios encontrado"),
            @ApiResponse(responseCode = "404", description = "Elemento del catalogo de precios no encontrado", content = @Content)
    })
    public ResponseEntity<CatalogoPrecioResponseDTO> buscarId(@PathVariable Long id) {
        return ResponseEntity.ok().body(catalogoPrecioService.buscarPorId(id));
    }

    @Operation(summary = "Eliminar elemento del catalogo de precios", description = "Permite eliminar un elemento del catalogo de precios mediante su ID")
    @DeleteMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Elemento del catalogo de precios eliminado correctamente"),
            @ApiResponse(responseCode = "404", description = "Elemento del catalogo de precios no encontrado", content = @Content)
    })
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        catalogoPrecioService.eliminar(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
