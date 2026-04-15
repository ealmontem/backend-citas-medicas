package com.ealmonte.app.controller;

import com.ealmonte.app.dto.EspecialidadRequestDTO;
import com.ealmonte.app.dto.EspecialidadResponseDTO;
import com.ealmonte.app.service.EspecialidadService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/especialidades")
@CrossOrigin(origins = "http://localhost:5173")
public class EspecialidadController {

    private final EspecialidadService especialidadService;

    public EspecialidadController(EspecialidadService especialidadService) {
        this.especialidadService = especialidadService;
    }

    // GET /api/especialidades
    @GetMapping
    public ResponseEntity<List<EspecialidadResponseDTO>> listarActivas() {
        return ResponseEntity.ok(especialidadService.listarActivas());
    }

    // GET /api/especialidades/inactivas
    @GetMapping("/inactivas")
    public ResponseEntity<List<EspecialidadResponseDTO>> listarInactivas() {
        return ResponseEntity.ok(especialidadService.listarInactivas());
    }

    // GET /api/especialidades/{id}
    @GetMapping("/{id}")
    public ResponseEntity<EspecialidadResponseDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(especialidadService.obtenerPorId(id));
    }

    // GET /api/especialidades/buscar?termino=
    @GetMapping("/buscar")
    public ResponseEntity<List<EspecialidadResponseDTO>> buscar(@RequestParam String termino) {
        return ResponseEntity.ok(especialidadService.buscar(termino));
    }

    // POST /api/especialidades
    @PostMapping
    public ResponseEntity<EspecialidadResponseDTO> crear(@Valid @RequestBody EspecialidadRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(especialidadService.crear(dto));
    }

    // PUT /api/especialidades/{id}
    @PutMapping("/{id}")
    public ResponseEntity<EspecialidadResponseDTO> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody EspecialidadRequestDTO dto) {
        return ResponseEntity.ok(especialidadService.actualizar(id, dto));
    }

    // DELETE /api/especialidades/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        especialidadService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    // PUT /api/especialidades/{id}/reactivar
    @PutMapping("/{id}/reactivar")
    public ResponseEntity<EspecialidadResponseDTO> reactivar(@PathVariable Long id) {
        return ResponseEntity.ok(especialidadService.reactivar(id));
    }
}
