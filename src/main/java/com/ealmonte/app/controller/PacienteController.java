package com.ealmonte.app.controller;

import com.ealmonte.app.dto.PacienteRequestDTO;
import com.ealmonte.app.dto.PacienteResponseDTO;
import com.ealmonte.app.service.PacienteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para el módulo Paciente.
 *
 * Expone los endpoints de la API bajo la ruta base /api/pacientes.
 *
 * Responsabilidades:
 * - Recibir peticiones HTTP
 * - Delegar la lógica al Service
 * - Retornar respuestas HTTP con el status code apropiado
 *
 * @RestController combina @Controller + @ResponseBody,
 * lo que hace que todos los métodos retornen JSON automáticamente.
 *
 * @RequestMapping define la ruta base para todos los endpoints.
 *
 * @CrossOrigin permite peticiones desde el frontend React
 * que corre en un puerto diferente (ej: localhost:5173).
 */
@RestController
@RequestMapping("/api/pacientes")
@CrossOrigin(origins = "http://localhost:5173")
public class PacienteController {

    /**
     * Servicio inyectado por constructor.
     * Contiene toda la lógica de negocio del módulo.
     */
    private final PacienteService pacienteService;

    public PacienteController(PacienteService pacienteService) {
        this.pacienteService = pacienteService;
    }

    // ─────────────────────────────────────────
    // GET — Consultas
    // ─────────────────────────────────────────

    /**
     * Lista todos los pacientes activos del sistema.
     *
     * GET /api/pacientes
     *
     * @return 200 OK con lista de pacientes activos
     */
    @GetMapping
    public ResponseEntity<List<PacienteResponseDTO>> listarActivos() {
        return ResponseEntity.ok(pacienteService.listarActivos());
    }

    /**
     * Lista todos los pacientes inactivos (soft deleted).
     *
     * GET /api/pacientes/inactivos
     *
     * IMPORTANTE: Este endpoint debe declararse ANTES de
     * /{id} para que Spring no interprete "inactivos" como un ID.
     *
     * @return 200 OK con lista de pacientes inactivos
     */
    @GetMapping("/inactivos")
    public ResponseEntity<List<PacienteResponseDTO>> listarInactivos() {
        return ResponseEntity.ok(pacienteService.listarInactivos());
    }

    /**
     * Busca pacientes activos por nombre, apellido o cédula.
     *
     * GET /api/pacientes/buscar?termino=juan
     *
     * IMPORTANTE: Igual que /inactivos, debe ir antes de /{id}.
     *
     * @param termino texto a buscar (query parameter)
     * @return 200 OK con lista de pacientes que coinciden
     */
    @GetMapping("/buscar")
    public ResponseEntity<List<PacienteResponseDTO>> buscar(
            @RequestParam String termino) {
        return ResponseEntity.ok(pacienteService.buscarPorTermino(termino));
    }

    /**
     * Obtiene un paciente activo por su ID.
     *
     * GET /api/pacientes/{id}
     *
     * @param id identificador del paciente (path variable)
     * @return 200 OK con datos del paciente
     *         404 Not Found si no existe o está inactivo
     */
    @GetMapping("/{id}")
    public ResponseEntity<PacienteResponseDTO> buscarPorId(
            @PathVariable Long id) {
        return ResponseEntity.ok(pacienteService.buscarPorId(id));
    }

    // ─────────────────────────────────────────
    // POST — Crear
    // ─────────────────────────────────────────

    /**
     * Crea un nuevo paciente en el sistema.
     *
     * POST /api/pacientes
     * Body: JSON con datos del paciente (PacienteRequestDTO)
     *
     * @Valid activa las validaciones definidas en el DTO
     * (@NotBlank, @Email, @Past, etc.). Si alguna falla,
     * GlobalExceptionHandler retorna 400 con detalle de errores.
     *
     * @param dto datos del nuevo paciente
     * @return 201 Created con el paciente creado (incluye ID generado)
     *         400 Bad Request si los datos no pasan validación
     *         409 Conflict si la cédula ya está registrada
     */
    @PostMapping
    public ResponseEntity<PacienteResponseDTO> crear(
            @Valid @RequestBody PacienteRequestDTO dto) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(pacienteService.crear(dto));
    }

    // ─────────────────────────────────────────
    // PUT — Actualizar
    // ─────────────────────────────────────────

    /**
     * Actualiza los datos de un paciente activo existente.
     *
     * PUT /api/pacientes/{id}
     * Body: JSON con los nuevos datos del paciente
     *
     * @param id  identificador del paciente a actualizar
     * @param dto nuevos datos del paciente
     * @return 200 OK con los datos actualizados
     *         400 Bad Request si los datos no pasan validación
     *         404 Not Found si el paciente no existe
     *         409 Conflict si la nueva cédula ya pertenece a otro paciente
     */
    @PutMapping("/{id}")
    public ResponseEntity<PacienteResponseDTO> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody PacienteRequestDTO dto) {
        return ResponseEntity.ok(pacienteService.actualizar(id, dto));
    }

    /**
     * Reactiva un paciente que fue desactivado (soft deleted).
     *
     * PUT /api/pacientes/{id}/reactivar
     *
     * IMPORTANTE: Debe declararse antes de /{id} para evitar
     * ambigüedad con el endpoint de actualizar.
     *
     * @param id identificador del paciente a reactivar
     * @return 200 OK con los datos del paciente reactivado
     *         404 Not Found si no existe ningún paciente inactivo con ese ID
     */
    @PutMapping("/{id}/reactivar")
    public ResponseEntity<PacienteResponseDTO> reactivar(
            @PathVariable Long id) {
        return ResponseEntity.ok(pacienteService.reactivar(id));
    }

    // ─────────────────────────────────────────
    // DELETE — Soft Delete
    // ─────────────────────────────────────────

    /**
     * Realiza un Soft Delete del paciente (no lo elimina físicamente).
     *
     * DELETE /api/pacientes/{id}
     *
     * Cambia activo = false en la BD.
     * El paciente puede ser reactivado posteriormente.
     *
     * @param id identificador del paciente a desactivar
     * @return 204 No Content si se desactivó correctamente
     *         404 Not Found si el paciente no existe
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        pacienteService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}