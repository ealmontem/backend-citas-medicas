package com.ealmonte.app.service;

import com.ealmonte.app.dto.ConsultaRequestDTO;
import com.ealmonte.app.dto.ConsultaResponseDTO;
import com.ealmonte.app.dto.RecetaMedicamentoDTO;
import com.ealmonte.app.model.Cita;
import com.ealmonte.app.model.Consulta;
import com.ealmonte.app.model.Doctor;
import com.ealmonte.app.model.Paciente;
import com.ealmonte.app.model.RecetaMedicamento;
import com.ealmonte.app.repository.CitaRepository;
import com.ealmonte.app.repository.ConsultaRepository;
import com.ealmonte.app.repository.DoctorRepository;
import com.ealmonte.app.repository.PacienteRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ConsultaService {

    private final ConsultaRepository  consultaRepository;
    private final CitaRepository      citaRepository;
    private final PacienteRepository  pacienteRepository;
    private final DoctorRepository    doctorRepository;

    public ConsultaService(ConsultaRepository consultaRepository,
                           CitaRepository citaRepository,
                           PacienteRepository pacienteRepository,
                           DoctorRepository doctorRepository) {
        this.consultaRepository = consultaRepository;
        this.citaRepository     = citaRepository;
        this.pacienteRepository = pacienteRepository;
        this.doctorRepository   = doctorRepository;
    }

    // ─── Listar todas ────────────────────────────────────────────────────────
    @Transactional(readOnly = true)
    public List<ConsultaResponseDTO> listar() {
        return consultaRepository.findAll()
                .stream()
                .map(ConsultaResponseDTO::fromEntity)
                .toList();
    }

    // ─── Obtener por ID ──────────────────────────────────────────────────────
    @Transactional(readOnly = true)
    public ConsultaResponseDTO obtenerPorId(Long id) {
        return ConsultaResponseDTO.fromEntity(buscarPorId(id));
    }

    // ─── Obtener por cita ────────────────────────────────────────────────────
    @Transactional(readOnly = true)
    public ConsultaResponseDTO obtenerPorCita(Long citaId) {
        Consulta consulta = consultaRepository.findByCitaId(citaId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No existe una consulta para la cita con id: " + citaId));
        return ConsultaResponseDTO.fromEntity(consulta);
    }

    // ─── Historial por paciente ──────────────────────────────────────────────
    @Transactional(readOnly = true)
    public List<ConsultaResponseDTO> historialPorPaciente(Long pacienteId) {
        return consultaRepository.findByPacienteIdOrderByFechaRegistroDesc(pacienteId)
                .stream()
                .map(ConsultaResponseDTO::fromEntity)
                .toList();
    }

    // ─── Historial por doctor ────────────────────────────────────────────────
    @Transactional(readOnly = true)
    public List<ConsultaResponseDTO> historialPorDoctor(Long doctorId) {
        return consultaRepository.findByDoctorIdOrderByFechaRegistroDesc(doctorId)
                .stream()
                .map(ConsultaResponseDTO::fromEntity)
                .toList();
    }

    // ─── Crear ───────────────────────────────────────────────────────────────
    public ConsultaResponseDTO crear(ConsultaRequestDTO dto) {

        // Validar que la cita exista y no tenga consulta previa
        Cita cita = citaRepository.findById(dto.getCitaId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Cita no encontrada con id: " + dto.getCitaId()));

        if (consultaRepository.existsByCitaId(dto.getCitaId())) {
            throw new IllegalStateException(
                    "Ya existe una consulta registrada para la cita con id: " + dto.getCitaId());
        }

        Paciente paciente = pacienteRepository.findById(dto.getPacienteId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Paciente no encontrado con id: " + dto.getPacienteId()));

        Doctor doctor = doctorRepository.findById(dto.getDoctorId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Doctor no encontrado con id: " + dto.getDoctorId()));

        Consulta consulta = new Consulta();
        consulta.setCita(cita);
        consulta.setPaciente(paciente);
        consulta.setDoctor(doctor);

        mapearCampos(consulta, dto);
        mapearMedicamentos(consulta, dto);

        // Marcar la cita como COMPLETADA al registrar la consulta
        cita.setEstado(Cita.Estado.COMPLETADA);
        citaRepository.save(cita);

        return ConsultaResponseDTO.fromEntity(consultaRepository.save(consulta));
    }

    // ─── Actualizar ──────────────────────────────────────────────────────────
    public ConsultaResponseDTO actualizar(Long id, ConsultaRequestDTO dto) {
        Consulta consulta = buscarPorId(id);

        mapearCampos(consulta, dto);

        // Reemplazar medicamentos (orphanRemoval = true se encarga de borrar los viejos)
        consulta.getMedicamentos().clear();
        mapearMedicamentos(consulta, dto);

        return ConsultaResponseDTO.fromEntity(consultaRepository.save(consulta));
    }

    // ─── Helpers privados ────────────────────────────────────────────────────

    private void mapearCampos(Consulta consulta, ConsultaRequestDTO dto) {
        consulta.setPresionArterial(dto.getPresionArterial());
        consulta.setTemperatura(dto.getTemperatura());
        consulta.setPeso(dto.getPeso());
        consulta.setTalla(dto.getTalla());
        consulta.setFrecuenciaCardiaca(dto.getFrecuenciaCardiaca());
        consulta.setMotivoConsulta(dto.getMotivoConsulta());
        consulta.setSintomas(dto.getSintomas());
        consulta.setDiagnostico(dto.getDiagnostico());
        consulta.setTratamiento(dto.getTratamiento());
        consulta.setObservaciones(dto.getObservaciones());
    }

    private void mapearMedicamentos(Consulta consulta, ConsultaRequestDTO dto) {
        if (dto.getMedicamentos() == null || dto.getMedicamentos().isEmpty()) return;

        for (RecetaMedicamentoDTO m : dto.getMedicamentos()) {
            RecetaMedicamento receta = new RecetaMedicamento();
            receta.setConsulta(consulta);
            receta.setMedicamento(m.getMedicamento());
            receta.setDosis(m.getDosis());
            receta.setFrecuencia(m.getFrecuencia());
            receta.setDuracion(m.getDuracion());
            receta.setObservaciones(m.getObservaciones());
            consulta.getMedicamentos().add(receta);
        }
    }

    private Consulta buscarPorId(Long id) {
        return consultaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Consulta no encontrada con id: " + id));
    }
}
