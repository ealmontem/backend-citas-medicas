package com.ealmonte.app.service;

import com.ealmonte.app.dto.DoctorRequestDTO;
import com.ealmonte.app.dto.DoctorResponseDTO;
import com.ealmonte.app.exception.ResourceNotFoundException;
import com.ealmonte.app.model.Doctor;
import com.ealmonte.app.model.Especialidad;
import com.ealmonte.app.repository.DoctorRepository;
import com.ealmonte.app.repository.EspecialidadRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final EspecialidadRepository especialidadRepository;

    public DoctorService(DoctorRepository doctorRepository,
                         EspecialidadRepository especialidadRepository) {
        this.doctorRepository       = doctorRepository;
        this.especialidadRepository = especialidadRepository;
    }

    // ─────────────────────────────────────────
    // Lectura
    // ─────────────────────────────────────────

    @Transactional(readOnly = true)
    public List<DoctorResponseDTO> listarActivos() {
        return doctorRepository.findAll()
                .stream()
                .map(DoctorResponseDTO::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<DoctorResponseDTO> listarInactivos() {
        return doctorRepository.findAllInactivos()
                .stream()
                .map(DoctorResponseDTO::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public DoctorResponseDTO obtenerPorId(Long id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor", "id", id));
        return DoctorResponseDTO.fromEntity(doctor);
    }

    @Transactional(readOnly = true)
    public List<DoctorResponseDTO> buscar(String termino) {
        return doctorRepository.buscarActivos(termino)
                .stream()
                .map(DoctorResponseDTO::fromEntity)
                .toList();
    }

    // ─────────────────────────────────────────
    // Escritura
    // ─────────────────────────────────────────

    @Transactional
    public DoctorResponseDTO crear(DoctorRequestDTO dto) {
        Especialidad especialidad = especialidadRepository.findById(dto.getEspecialidadId())
                .orElseThrow(() -> new ResourceNotFoundException("Especialidad", "id", dto.getEspecialidadId()));

        Doctor doctor = new Doctor();
        doctor.setNombre(dto.getNombre());
        doctor.setApellido(dto.getApellido());
        doctor.setCedula(dto.getCedula());
        doctor.setEmail(dto.getEmail());
        doctor.setTelefono(dto.getTelefono());
        doctor.setEspecialidad(especialidad);

        return DoctorResponseDTO.fromEntity(doctorRepository.save(doctor));
    }

    @Transactional
    public DoctorResponseDTO actualizar(Long id, DoctorRequestDTO dto) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor", "id", id));

        Especialidad especialidad = especialidadRepository.findById(dto.getEspecialidadId())
                .orElseThrow(() -> new ResourceNotFoundException("Especialidad", "id", dto.getEspecialidadId()));

        doctor.setNombre(dto.getNombre());
        doctor.setApellido(dto.getApellido());
        doctor.setCedula(dto.getCedula());
        doctor.setEmail(dto.getEmail());
        doctor.setTelefono(dto.getTelefono());
        doctor.setEspecialidad(especialidad);

        return DoctorResponseDTO.fromEntity(doctorRepository.save(doctor));
    }

    @Transactional
    public void eliminar(Long id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor", "id", id));
        doctor.setActivo(false);
        doctorRepository.save(doctor);
    }

    @Transactional
    public DoctorResponseDTO reactivar(Long id) {
        Doctor doctor = doctorRepository.findAllInactivos()
                .stream()
                .filter(d -> d.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Doctor inactivo", "id", id));
        doctor.setActivo(true);
        return DoctorResponseDTO.fromEntity(doctorRepository.save(doctor));
    }
}
