package com.ealmonte.app.service;

import com.ealmonte.app.dto.EspecialidadRequestDTO;
import com.ealmonte.app.dto.EspecialidadResponseDTO;
import com.ealmonte.app.exception.ResourceNotFoundException;
import com.ealmonte.app.model.Especialidad;
import com.ealmonte.app.repository.EspecialidadRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EspecialidadService {

    private final EspecialidadRepository especialidadRepository;

    public EspecialidadService(EspecialidadRepository especialidadRepository) {
        this.especialidadRepository = especialidadRepository;
    }

    // ─────────────────────────────────────────
    // Lectura
    // ─────────────────────────────────────────

    @Transactional(readOnly = true)
    public List<EspecialidadResponseDTO> listarActivas() {
        return especialidadRepository.findAll()
                .stream()
                .map(EspecialidadResponseDTO::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<EspecialidadResponseDTO> listarInactivas() {
        return especialidadRepository.findAllInactivas()
                .stream()
                .map(EspecialidadResponseDTO::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public EspecialidadResponseDTO obtenerPorId(Long id) {
        Especialidad especialidad = especialidadRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Especialidad", "id", id));
        return EspecialidadResponseDTO.fromEntity(especialidad);
    }

    @Transactional(readOnly = true)
    public List<EspecialidadResponseDTO> buscar(String termino) {
        return especialidadRepository.buscarActivas(termino)
                .stream()
                .map(EspecialidadResponseDTO::fromEntity)
                .toList();
    }

    // ─────────────────────────────────────────
    // Escritura
    // ─────────────────────────────────────────

    @Transactional
    public EspecialidadResponseDTO crear(EspecialidadRequestDTO dto) {
        Especialidad especialidad = new Especialidad();
        especialidad.setNombre(dto.getNombre());
        especialidad.setDescripcion(dto.getDescripcion());
        return EspecialidadResponseDTO.fromEntity(especialidadRepository.save(especialidad));
    }

    @Transactional
    public EspecialidadResponseDTO actualizar(Long id, EspecialidadRequestDTO dto) {
        Especialidad especialidad = especialidadRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Especialidad", "id", id));
        especialidad.setNombre(dto.getNombre());
        especialidad.setDescripcion(dto.getDescripcion());
        return EspecialidadResponseDTO.fromEntity(especialidadRepository.save(especialidad));
    }

    @Transactional
    public void eliminar(Long id) {
        Especialidad especialidad = especialidadRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Especialidad", "id", id));
        especialidad.setActivo(false);
        especialidadRepository.save(especialidad);
    }

    @Transactional
    public EspecialidadResponseDTO reactivar(Long id) {
        Especialidad especialidad = especialidadRepository.findAllInactivas()
                .stream()
                .filter(e -> e.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Especialidad inactiva", "id", id));
        especialidad.setActivo(true);
        return EspecialidadResponseDTO.fromEntity(especialidadRepository.save(especialidad));
    }
}
