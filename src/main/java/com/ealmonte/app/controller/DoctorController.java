package com.ealmonte.app.controller;

import com.ealmonte.app.dto.DoctorRequestDTO;
import com.ealmonte.app.dto.DoctorResponseDTO;
import com.ealmonte.app.service.DoctorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctores")
@CrossOrigin(origins = "http://localhost:5173")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    // GET /api/doctores
    @GetMapping
    public ResponseEntity<List<DoctorResponseDTO>> listarActivos() {
        return ResponseEntity.ok(doctorService.listarActivos());
    }

    // GET /api/doctores/inactivos
    @GetMapping("/inactivos")
    public ResponseEntity<List<DoctorResponseDTO>> listarInactivos() {
        return ResponseEntity.ok(doctorService.listarInactivos());
    }

    // GET /api/doctores/{id}
    @GetMapping("/{id}")
    public ResponseEntity<DoctorResponseDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(doctorService.obtenerPorId(id));
    }

    // GET /api/doctores/buscar?termino=
    @GetMapping("/buscar")
    public ResponseEntity<List<DoctorResponseDTO>> buscar(@RequestParam String termino) {
        return ResponseEntity.ok(doctorService.buscar(termino));
    }

    // POST /api/doctores
    @PostMapping
    public ResponseEntity<DoctorResponseDTO> crear(@Valid @RequestBody DoctorRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(doctorService.crear(dto));
    }

    // PUT /api/doctores/{id}
    @PutMapping("/{id}")
    public ResponseEntity<DoctorResponseDTO> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody DoctorRequestDTO dto) {
        return ResponseEntity.ok(doctorService.actualizar(id, dto));
    }

    // DELETE /api/doctores/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        doctorService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    // PUT /api/doctores/{id}/reactivar
    @PutMapping("/{id}/reactivar")
    public ResponseEntity<DoctorResponseDTO> reactivar(@PathVariable Long id) {
        return ResponseEntity.ok(doctorService.reactivar(id));
    }
}
