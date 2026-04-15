package com.ealmonte.app.service;

import com.ealmonte.app.dto.CitaRequestDTO;
import com.ealmonte.app.dto.CitaResponseDTO;
import com.ealmonte.app.model.Cita;
import com.ealmonte.app.model.Doctor;
import com.ealmonte.app.model.Paciente;
import com.ealmonte.app.repository.CitaRepository;
import com.ealmonte.app.repository.DoctorRepository;
import com.ealmonte.app.repository.PacienteRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CitaService {

    private final CitaRepository    citaRepository;
    private final PacienteRepository pacienteRepository;
    private final DoctorRepository   doctorRepository;

    public CitaService(CitaRepository citaRepository,
                       PacienteRepository pacienteRepository,
                       DoctorRepository doctorRepository) {
        this.citaRepository     = citaRepository;
        this.pacienteRepository = pacienteRepository;
        this.doctorRepository   = doctorRepository;
    }

    // ─── Listar todas ───
    @Transactional(readOnly = true)
    public List<CitaResponseDTO> listar() {
        return citaRepository.findAll()
                .stream()
                .map(CitaResponseDTO::fromEntity)
                .toList();
    }

    // ─── Obtener por ID ───
    @Transactional(readOnly = true)
    public CitaResponseDTO obtenerPorId(Long id) {
        return CitaResponseDTO.fromEntity(buscarPorId(id));
    }

    // ─── Listar por paciente ───
    @Transactional(readOnly = true)
    public List<CitaResponseDTO> listarPorPaciente(Long pacienteId) {
        return citaRepository.findByPacienteId(pacienteId)
                .stream()
                .map(CitaResponseDTO::fromEntity)
                .toList();
    }

    // ─── Listar por doctor ───
    @Transactional(readOnly = true)
    public List<CitaResponseDTO> listarPorDoctor(Long doctorId) {
        return citaRepository.findByDoctorId(doctorId)
                .stream()
                .map(CitaResponseDTO::fromEntity)
                .toList();
    }

    // ─── Crear ───
    public CitaResponseDTO crear(CitaRequestDTO dto) {
        Paciente paciente = pacienteRepository.findById(dto.getPacienteId())
                .orElseThrow(() -> new EntityNotFoundException("Paciente no encontrado con id: " + dto.getPacienteId()));

        Doctor doctor = doctorRepository.findById(dto.getDoctorId())
                .orElseThrow(() -> new EntityNotFoundException("Doctor no encontrado con id: " + dto.getDoctorId()));

        Cita cita = new Cita();
        cita.setPaciente(paciente);
        cita.setDoctor(doctor);
        cita.setFecha(dto.getFecha());
        cita.setHora(dto.getHora());
        cita.setMotivo(dto.getMotivo());
        cita.setNotas(dto.getNotas());
        cita.setEstado(Cita.Estado.PENDIENTE);

        return CitaResponseDTO.fromEntity(citaRepository.save(cita));
    }

    // ─── Actualizar ───
    public CitaResponseDTO actualizar(Long id, CitaRequestDTO dto) {
        Cita cita = buscarPorId(id);

        Paciente paciente = pacienteRepository.findById(dto.getPacienteId())
                .orElseThrow(() -> new EntityNotFoundException("Paciente no encontrado con id: " + dto.getPacienteId()));

        Doctor doctor = doctorRepository.findById(dto.getDoctorId())
                .orElseThrow(() -> new EntityNotFoundException("Doctor no encontrado con id: " + dto.getDoctorId()));

        cita.setPaciente(paciente);
        cita.setDoctor(doctor);
        cita.setFecha(dto.getFecha());
        cita.setHora(dto.getHora());
        cita.setMotivo(dto.getMotivo());
        cita.setNotas(dto.getNotas());

        return CitaResponseDTO.fromEntity(citaRepository.save(cita));
    }

    // ─── Cambiar estado ───
    public CitaResponseDTO cambiarEstado(Long id, String estado) {
        Cita cita = buscarPorId(id);
        try {
            cita.setEstado(Cita.Estado.valueOf(estado.toUpperCase()));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Estado inválido: " + estado + ". Valores permitidos: PENDIENTE, CANCELADA, COMPLETADA");
        }
        return CitaResponseDTO.fromEntity(citaRepository.save(cita));
    }

    // ─── Cancelar (soft) ───
    public void cancelar(Long id) {
        Cita cita = buscarPorId(id);
        cita.setEstado(Cita.Estado.CANCELADA);
        citaRepository.save(cita);
    }

    // ─── Helper ───
    private Cita buscarPorId(Long id) {
        return citaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Cita no encontrada con id: " + id));
    }
}