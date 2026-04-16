package com.ealmonte.app.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;
import java.util.List;

/**
 * DTO de entrada para crear o actualizar una consulta médica.
 * La cita, paciente y doctor se identifican por ID.
 * Los medicamentos se incluyen como lista embebida.
 */
public class ConsultaRequestDTO {

    @NotNull(message = "La cita es obligatoria")
    private Long citaId;

    @NotNull(message = "El paciente es obligatorio")
    private Long pacienteId;

    @NotNull(message = "El doctor es obligatorio")
    private Long doctorId;

    // ─── Signos vitales ──────────────────────────────────────────────────────

    @Size(max = 20, message = "Máximo 20 caracteres")
    private String presionArterial;

    private Double temperatura;
    private Double peso;
    private Double talla;
    private Integer frecuenciaCardiaca;

    // ─── Evaluación clínica ──────────────────────────────────────────────────

    @Size(max = 2000, message = "Máximo 2000 caracteres")
    private String motivoConsulta;

    @Size(max = 2000, message = "Máximo 2000 caracteres")
    private String sintomas;

    @Size(max = 2000, message = "Máximo 2000 caracteres")
    private String diagnostico;

    @Size(max = 2000, message = "Máximo 2000 caracteres")
    private String tratamiento;

    @Size(max = 2000, message = "Máximo 2000 caracteres")
    private String observaciones;

    // ─── Receta ──────────────────────────────────────────────────────────────

    @Valid
    private List<RecetaMedicamentoDTO> medicamentos = new ArrayList<>();

    public ConsultaRequestDTO() {}

    // ─── Getters y Setters ───────────────────────────────────────────────────

    public Long getCitaId() { return citaId; }
    public void setCitaId(Long citaId) { this.citaId = citaId; }

    public Long getPacienteId() { return pacienteId; }
    public void setPacienteId(Long pacienteId) { this.pacienteId = pacienteId; }

    public Long getDoctorId() { return doctorId; }
    public void setDoctorId(Long doctorId) { this.doctorId = doctorId; }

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
}
