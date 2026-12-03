package com.igmas.demo.controller;

import com.igmas.demo.dto.request.DetalleCotizacionRequestDTO;
import com.igmas.demo.dto.response.DetalleCotizacionResponseDTO;
import com.igmas.demo.service.impl.DetalleCotizacionServiceImpl;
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
@RequestMapping("/api/detalle-cotizacion")
@RequiredArgsConstructor
public class DetalleCotizacionController {

    private final DetalleCotizacionServiceImpl detalleCotizacionService;

    @Operation(summary = "Crear detalle de cotizacion", description = "Permite registrar un nuevo detalle de cotizacion en el sistema")
    @PostMapping
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Detalle de cotizacion creado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos invalidos o body mal estructurado", content = @Content)
    })
    public ResponseEntity<DetalleCotizacionResponseDTO> guardar(@Valid @RequestBody DetalleCotizacionRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(detalleCotizacionService.guardar(dto));
    }

    @Operation(summary = "Actualizar detalle de cotizacion", description = "Permite actualizar un detalle de cotizacion existente mediante su ID")
    @PutMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Detalle de cotizacion actualizado correctamente"),
            @ApiResponse(responseCode = "404", description = "Detalle de cotizacion no encontrado", content = @Content),
            @ApiResponse(responseCode = "400", description = "Datos invalidos", content = @Content)
    })
    public ResponseEntity<DetalleCotizacionResponseDTO> actualizar(@Valid @RequestBody DetalleCotizacionRequestDTO dto, @PathVariable Long id) {
        return ResponseEntity.ok().body(detalleCotizacionService.actualizar(id, dto));
    }

    @Operation(summary = "Listar detalle de cotizacions", description = "Obtiene todos los detalle de cotizacions registrados en el sistema")
    @GetMapping
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista obtenida correctamente")
    })
    public ResponseEntity<List<DetalleCotizacionResponseDTO>> listarTodos() {
        return ResponseEntity.ok().body(detalleCotizacionService.listar());
    }

    @Operation(summary = "Buscar detalle de cotizacion por ID", description = "Obtiene la informacion de un detalle de cotizacion mediante su ID")
    @GetMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Detalle de cotizacion encontrado"),
            @ApiResponse(responseCode = "404", description = "Detalle de cotizacion no encontrado", content = @Content)
    })
    public ResponseEntity<DetalleCotizacionResponseDTO> buscarId(@PathVariable Long id) {
        return ResponseEntity.ok().body(detalleCotizacionService.buscarPorId(id));
    }

    @Operation(summary = "Eliminar detalle de cotizacion", description = "Permite eliminar un detalle de cotizacion mediante su ID")
    @DeleteMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Detalle de cotizacion eliminado correctamente"),
            @ApiResponse(responseCode = "404", description = "Detalle de cotizacion no encontrado", content = @Content)
    })
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        detalleCotizacionService.eliminar(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
