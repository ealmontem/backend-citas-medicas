package com.ealmonte.app.dto;

import com.ealmonte.app.model.Consulta;
import com.ealmonte.app.model.RecetaMedicamento;

import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO de salida para una consulta médica.
 * Incluye datos del paciente, doctor, cita, signos vitales,
 * evaluación clínica y lista de medicamentos recetados.
 */
public class ConsultaResponseDTO {

    private Long id;

    // ─── Cita ────────────────────────────────────────────────────────────────
    private Long citaId;

    // ─── Paciente ────────────────────────────────────────────────────────────
    private Long pacienteId;
    private String pacienteNombre;

    // ─── Doctor ──────────────────────────────────────────────────────────────
    private Long doctorId;
    private String doctorNombre;

    // ─── Signos vitales ──────────────────────────────────────────────────────
    private String presionArterial;
    private Double temperatura;
    private Double peso;
    private Double talla;
    private Integer frecuenciaCardiaca;

    // ─── Evaluación clínica ──────────────────────────────────────────────────
    private String motivoConsulta;
    private String sintomas;
    private String diagnostico;
    private String tratamiento;
    private String observaciones;

    // ─── Receta ──────────────────────────────────────────────────────────────
    private List<RecetaMedicamentoDTO> medicamentos;

    // ─── Auditoría ───────────────────────────────────────────────────────────
    private LocalDateTime fechaRegistro;

    public ConsultaResponseDTO() {}

    // ─── Factory method ──────────────────────────────────────────────────────

    public static ConsultaResponseDTO fromEntity(Consulta c) {
        ConsultaResponseDTO dto = new ConsultaResponseDTO();

        dto.id              = c.getId();
        dto.citaId          = c.getCita().getId();
        dto.pacienteId      = c.getPaciente().getId();
        dto.pacienteNombre  = c.getPaciente().getNombre() + " " + c.getPaciente().getApellido();
        dto.doctorId        = c.getDoctor().getId();
        dto.doctorNombre    = "Dr. " + c.getDoctor().getNombre() + " " + c.getDoctor().getApellido();
        dto.presionArterial = c.getPresionArterial();
        dto.temperatura     = c.getTemperatura();
        dto.peso            = c.getPeso();
        dto.talla           = c.getTalla();
        dto.frecuenciaCardiaca = c.getFrecuenciaCardiaca();
        dto.motivoConsulta  = c.getMotivoConsulta();
        dto.sintomas        = c.getSintomas();
        dto.diagnostico     = c.getDiagnostico();
        dto.tratamiento     = c.getTratamiento();
        dto.observaciones   = c.getObservaciones();
        dto.fechaRegistro   = c.getFechaRegistro();

        dto.medicamentos = c.getMedicamentos().stream()
                .map(m -> {
                    RecetaMedicamentoDTO r = new RecetaMedicamentoDTO();
                    r.setId(m.getId());
                    r.setMedicamento(m.getMedicamento());
                    r.setDosis(m.getDosis());
                    r.setFrecuencia(m.getFrecuencia());
                    r.setDuracion(m.getDuracion());
                    r.setObservaciones(m.getObservaciones());
                    return r;
                })
                .toList();

        return dto;
    }

    // ─── Getters y Setters ───────────────────────────────────────────────────

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getCitaId() { return citaId; }
    public void setCitaId(Long citaId) { this.citaId = citaId; }

    public Long getPacienteId() { return pacienteId; }
    public void setPacienteId(Long pacienteId) { this.pacienteId = pacienteId; }

    public String getPacienteNombre() { return pacienteNombre; }
    public void setPacienteNombre(String pacienteNombre) { this.pacienteNombre = pacienteNombre; }

    public Long getDoctorId() { return doctorId; }
    public void setDoctorId(Long doctorId) { this.doctorId = doctorId; }

    public String getDoctorNombre() { return doctorNombre; }
    public void setDoctorNombre(String doctorNombre) { this.doctorNombre = doctorNombre; }

    public String getPresionArterial() { return presionArterial; }
    public void setPresionArterial(String presionArterial) { this.presionArterial = presionArterial; }

    public Double getTemperatura() { return temperatura; }
    public void setTemperatura(Double temperatura) { this.temperatura = temperatura; }

    public Double getPeso() { return peso; }
    public void setPeso(Double peso) { this.peso = peso; }

    public Double getTalla() { return talla; }
    public void setTalla(Double talla) { this.talla = talla; }

    public Integer getFrecuenciaCardiaca() { return frecuenciaCardiaca; }
    public void setFrecuenciaCardiaca(Integer frecuenciaCardiaca) { this.frecuenciaCardiaca = frecuenciaCardiaca; }

    public String getMotivoConsulta() { return motivoConsulta; }
    public void setMotivoConsulta(String motivoConsulta) { this.motivoConsulta = motivoConsulta; }

    public String getSintomas() { return sintomas; }
    public void setSintomas(String sintomas) { this.sintomas = sintomas; }

    public String getDiagnostico() { return diagnostico; }
    public void setDiagnostico(String diagnostico) { this.diagnostico = diagnostico; }

    public String getTratamiento() { return tratamiento; }
    public void setTratamiento(String tratamiento) { this.tratamiento = tratamiento; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    public List<RecetaMedicamentoDTO> getMedicamentos() { return medicamentos; }
    public void setMedicamentos(List<RecetaMedicamentoDTO> medicamentos) { this.medicamentos = medicamentos; }

    public LocalDateTime getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDateTime fechaRegistro) { this.fechaRegistro = fechaRegistro; }
}
