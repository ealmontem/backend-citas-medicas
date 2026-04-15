package com.ealmonte.app.service;

import com.ealmonte.app.dto.PacienteRequestDTO;
import com.ealmonte.app.dto.PacienteResponseDTO;
import com.ealmonte.app.exception.ResourceNotFoundException;
import com.ealmonte.app.model.Paciente;
import com.ealmonte.app.repository.PacienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Capa de servicio para la lógica de negocio del módulo Paciente.
 *
 * Responsabilidades:
 * - Validar reglas de negocio antes de persistir datos
 * - Convertir entre DTOs y entidades
 * - Coordinar operaciones con el Repository
 *
 * @Service marca esta clase como componente de Spring
 * para que pueda ser inyectada en el Controller.
 *
 * @Transactional en métodos de escritura garantiza que
 * si algo falla, la operación se revierte completamente.
 */
@Service
@Transactional(readOnly = true)
public class PacienteService {

    /**
     * Repositorio inyectado por constructor (buena práctica
     * recomendada sobre @Autowired en campo).
     */
    private final PacienteRepository pacienteRepository;

    public PacienteService(PacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
    }

    // ─────────────────────────────────────────
    // READ
    // ─────────────────────────────────────────

    /**
     * Retorna la lista de todos los pacientes activos.
     *
     * @SQLRestriction en la entidad garantiza que findAll()
     * solo retorne pacientes con activo = true.
     *
     * @return lista de PacienteResponseDTO de pacientes activos
     */
    public List<PacienteResponseDTO> listarActivos() {
        return pacienteRepository.findAll()
                .stream()
                .map(PacienteResponseDTO::fromEntity)
                .toList();
    }

    /**
     * Retorna la lista de todos los pacientes inactivos (soft deleted).
     *
     * Usa findInactivos() que ejecuta SQL nativo para
     * saltar el @SQLRestriction de la entidad.
     *
     * @return lista de PacienteResponseDTO de pacientes inactivos
     */
    public List<PacienteResponseDTO> listarInactivos() {
        return pacienteRepository.findInactivos()
                .stream()
                .map(PacienteResponseDTO::fromEntity)
                .toList();
    }

    /**
     * Busca un paciente activo por su ID.
     *
     * Lanza ResourceNotFoundException si el ID no existe
     * o el paciente está inactivo (@SQLRestriction lo filtra).
     *
     * @param id identificador del paciente
     * @return PacienteResponseDTO con los datos del paciente
     * @throws ResourceNotFoundException si no existe
     */
    public PacienteResponseDTO buscarPorId(Long id) {
        Paciente paciente = pacienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Paciente", "id", id));
        return PacienteResponseDTO.fromEntity(paciente);
    }

    /**
     * Busca pacientes activos cuyo nombre, apellido o cédula
     * contengan el término de búsqueda (case-insensitive).
     *
     * Si el término está vacío retorna todos los activos.
     *
     * @param termino texto a buscar
     * @return lista de pacientes que coinciden con el término
     */
    public List<PacienteResponseDTO> buscarPorTermino(String termino) {
        if (termino == null || termino.isBlank()) {
            return listarActivos();
        }
        return pacienteRepository.buscarPorTermino(termino.trim())
                .stream()
                .map(PacienteResponseDTO::fromEntity)
                .toList();
    }

    // ─────────────────────────────────────────
    // CREATE
    // ─────────────────────────────────────────

    /**
     * Crea un nuevo paciente en el sistema.
     *
     * Validaciones de negocio:
     * - La cédula no debe estar registrada en otro paciente activo.
     *
     * Flujo:
     * 1. Validar cédula duplicada
     * 2. Mapear DTO → entidad
     * 3. Persistir en BD
     * 4. Retornar DTO de respuesta
     *
     * @param dto datos del paciente a crear
     * @return PacienteResponseDTO con el paciente creado (incluye ID generado)
     * @throws IllegalArgumentException si la cédula ya está registrada
     */
    @Transactional
    public PacienteResponseDTO crear(PacienteRequestDTO dto) {
        // Validar que la cédula no esté duplicada
        if (pacienteRepository.existsByCedula(dto.getCedula())) {
            throw new IllegalArgumentException(
                    "Ya existe un paciente registrado con la cédula: " + dto.getCedula());
        }

        // Mapear DTO a entidad
        Paciente paciente = mapearDtoAEntidad(dto, new Paciente());

        // Guardar y retornar
        return PacienteResponseDTO.fromEntity(pacienteRepository.save(paciente));
    }

    // ─────────────────────────────────────────
    // UPDATE
    // ─────────────────────────────────────────

    /**
     * Actualiza los datos de un paciente activo existente.
     *
     * Validaciones de negocio:
     * - El paciente debe existir y estar activo.
     * - Si cambia la cédula, la nueva no debe pertenecer a otro paciente.
     *
     * Flujo:
     * 1. Buscar paciente por ID (lanza excepción si no existe)
     * 2. Validar cédula si fue modificada
     * 3. Actualizar campos
     * 4. Persistir cambios
     * 5. Retornar DTO actualizado
     *
     * @param id  identificador del paciente a actualizar
     * @param dto nuevos datos del paciente
     * @return PacienteResponseDTO con los datos actualizados
     * @throws ResourceNotFoundException si el paciente no existe
     * @throws IllegalArgumentException  si la nueva cédula ya está en uso
     */
    @Transactional
    public PacienteResponseDTO actualizar(Long id, PacienteRequestDTO dto) {
        // Verificar que el paciente existe
        Paciente paciente = pacienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Paciente", "id", id));

        // Validar cédula solo si fue modificada
        boolean cedulaCambio = !paciente.getCedula().equalsIgnoreCase(dto.getCedula());
        if (cedulaCambio && pacienteRepository.existsByCedula(dto.getCedula())) {
            throw new IllegalArgumentException(
                    "Ya existe un paciente registrado con la cédula: " + dto.getCedula());
        }

        // Actualizar campos
        mapearDtoAEntidad(dto, paciente);

        // Guardar y retornar
        return PacienteResponseDTO.fromEntity(pacienteRepository.save(paciente));
    }

    // ─────────────────────────────────────────
    // DELETE (Soft Delete)
    // ─────────────────────────────────────────

    /**
     * Realiza un Soft Delete del paciente.
     *
     * No elimina el registro físicamente de la BD.
     * Solo cambia el campo activo = false.
     *
     * Esto preserva el historial del paciente y permite
     * reactivarlo posteriormente si es necesario.
     *
     * @param id identificador del paciente a desactivar
     * @throws ResourceNotFoundException si el paciente no existe o ya está inactivo
     */
    @Transactional
    public void eliminar(Long id) {
        Paciente paciente = pacienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Paciente", "id", id));

        // Marcar como inactivo en lugar de eliminar físicamente
        paciente.setActivo(false);
        pacienteRepository.save(paciente);
    }

    // ─────────────────────────────────────────
    // REACTIVAR
    // ─────────────────────────────────────────

    /**
     * Reactiva un paciente que fue desactivado previamente.
     *
     * Usa SQL nativo para encontrar el paciente inactivo
     * ya que @SQLRestriction bloquea el findById normal.
     *
     * @param id identificador del paciente a reactivar
     * @return PacienteResponseDTO con el paciente reactivado
     * @throws ResourceNotFoundException si no existe ningún paciente
     *                                   inactivo con ese ID
     */
    @Transactional
    public PacienteResponseDTO reactivar(Long id) {
        // Buscamos en inactivos porque findById no los ve por @SQLRestriction
        Paciente paciente = pacienteRepository.findInactivos()
                .stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Paciente inactivo", "id", id));

        paciente.setActivo(true);
        return PacienteResponseDTO.fromEntity(pacienteRepository.save(paciente));
    }

    // ─────────────────────────────────────────
    // MÉTODO UTILITARIO PRIVADO
    // ─────────────────────────────────────────

    /**
     * Mapea los campos de un PacienteRequestDTO a una entidad Paciente.
     *
     * Se reutiliza tanto en crear() como en actualizar()
     * para evitar duplicar la lógica de mapeo.
     *
     * @param dto     datos de entrada del cliente
     * @param paciente entidad a poblar (nueva o existente)
     * @return entidad Paciente con los datos del DTO aplicados
     */
    private Paciente mapearDtoAEntidad(PacienteRequestDTO dto, Paciente paciente) {
        paciente.setNombre(dto.getNombre());
        paciente.setApellido(dto.getApellido());
        paciente.setCedula(dto.getCedula());
        paciente.setFechaNacimiento(dto.getFechaNacimiento());
        paciente.setTelefono(dto.getTelefono());
        paciente.setEmail(dto.getEmail());
        paciente.setDireccion(dto.getDireccion());
        paciente.setGenero(dto.getGenero());
        paciente.setTipoSangre(dto.getTipoSangre());
        return paciente;
    }
}