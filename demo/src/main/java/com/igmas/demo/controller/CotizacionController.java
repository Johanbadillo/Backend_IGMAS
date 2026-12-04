package com.igmas.demo.controller;

import com.igmas.demo.dto.request.CotizacionRequestDTO;
import com.igmas.demo.dto.response.CotizacionResponseDTO;
import com.igmas.demo.dto.response.CotizacionResumenResponseDTO;
import com.igmas.demo.service.impl.CotizacionServiceImpl;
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
@RequestMapping("/api/cotizacion")
@RequiredArgsConstructor
public class CotizacionController {

    private final CotizacionServiceImpl cotizacionService;

    @Operation(summary = "Crear cotizacion", description = "Permite registrar un nuevo cotizacion en el sistema")
    @PostMapping
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Cotizacion creado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos invalidos o body mal estructurado", content = @Content)
    })
    public ResponseEntity<CotizacionResponseDTO> guardar(@Valid @RequestBody CotizacionRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(cotizacionService.guardar(dto));
    }

    @Operation(summary = "Actualizar cotizacion", description = "Permite actualizar un cotizacion existente mediante su ID")
    @PutMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cotizacion actualizado correctamente"),
            @ApiResponse(responseCode = "404", description = "Cotizacion no encontrado", content = @Content),
            @ApiResponse(responseCode = "400", description = "Datos invalidos", content = @Content)
    })
    public ResponseEntity<CotizacionResponseDTO> actualizar(@Valid @RequestBody CotizacionRequestDTO dto, @PathVariable Long id) {
        return ResponseEntity.ok().body(cotizacionService.actualizar(id, dto));
    }

    @Operation(summary = "Listar cotizacions", description = "Obtiene todos los cotizacions registrados en el sistema")
    @GetMapping
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista obtenida correctamente")
    })
    public ResponseEntity<List<CotizacionResponseDTO>> listarTodos() {
        return ResponseEntity.ok().body(cotizacionService.listar());
    }

    @Operation(summary = "Buscar cotizacion por ID", description = "Obtiene la informacion de un cotizacion mediante su ID")
    @GetMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cotizacion encontrado"),
            @ApiResponse(responseCode = "404", description = "Cotizacion no encontrado", content = @Content)
    })
    public ResponseEntity<CotizacionResponseDTO> buscarId(@PathVariable Long id) {
        return ResponseEntity.ok().body(cotizacionService.buscarPorId(id));
    }

    @Operation(summary = "Obtener resumen financiero", description = "Calcula subtotales por rubro, AIU, IVA, gasto real, semaforo, utilidad real y rendimiento")
    @GetMapping("/{id}/resumen")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Resumen calculado correctamente"),
            @ApiResponse(responseCode = "404", description = "Cotizacion no encontrada", content = @Content)
    })
    public ResponseEntity<CotizacionResumenResponseDTO> resumen(@PathVariable Long id) {
        return ResponseEntity.ok().body(cotizacionService.resumen(id));
    }

    @Operation(summary = "Eliminar cotizacion", description = "Permite eliminar un cotizacion mediante su ID")
    @DeleteMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Cotizacion eliminado correctamente"),
            @ApiResponse(responseCode = "404", description = "Cotizacion no encontrado", content = @Content)
    })
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        cotizacionService.eliminar(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
