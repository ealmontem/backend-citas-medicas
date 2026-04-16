package com.ealmonte.app.controller;

import com.ealmonte.app.dto.ConsultaRequestDTO;
import com.ealmonte.app.dto.ConsultaResponseDTO;
import com.ealmonte.app.service.ConsultaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/consultas")
@CrossOrigin(origins = "http://localhost:5173")
public class ConsultaController {

    private final ConsultaService consultaService;

    public ConsultaController(ConsultaService consultaService) {
        this.consultaService = consultaService;
    }

    // GET /api/consultas
    @GetMapping
    public ResponseEntity<List<ConsultaResponseDTO>> listar() {
        return ResponseEntity.ok(consultaService.listar());
    }

    // GET /api/consultas/{id}
    @GetMapping("/{id}")
    public ResponseEntity<ConsultaResponseDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(consultaService.obtenerPorId(id));
    }

    // GET /api/consultas/cita/{citaId}
    // Útil para saber si una cita ya tiene consulta registrada
    @GetMapping("/cita/{citaId}")
    public ResponseEntity<ConsultaResponseDTO> obtenerPorCita(@PathVariable Long citaId) {
        return ResponseEntity.ok(consultaService.obtenerPorCita(citaId));
    }

    // GET /api/consultas/paciente/{pacienteId}
    @GetMapping("/paciente/{pacienteId}")
    public ResponseEntity<List<ConsultaResponseDTO>> historialPorPaciente(
            @PathVariable Long pacienteId) {
        return ResponseEntity.ok(consultaService.historialPorPaciente(pacienteId));
    }

    // GET /api/consultas/doctor/{doctorId}
    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<List<ConsultaResponseDTO>> historialPorDoctor(
            @PathVariable Long doctorId) {
        return ResponseEntity.ok(consultaService.historialPorDoctor(doctorId));
    }

    // POST /api/consultas
    @PostMapping
    public ResponseEntity<ConsultaResponseDTO> crear(
            @Valid @RequestBody ConsultaRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(consultaService.crear(dto));
    }

    // PUT /api/consultas/{id}
    @PutMapping("/{id}")
    public ResponseEntity<ConsultaResponseDTO> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody ConsultaRequestDTO dto) {
        return ResponseEntity.ok(consultaService.actualizar(id, dto));
    }
}
