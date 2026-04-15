package com.ealmonte.app.dto;

import com.ealmonte.app.model.Cita;
import java.time.LocalDate;
import java.time.LocalTime;

public class CitaResponseDTO {

    private Long id;
    private Long pacienteId;
    private String pacienteNombre;
    private Long doctorId;
    private String doctorNombre;
    private LocalDate fecha;
    private LocalTime hora;
    private String estado;
    private String motivo;
    private String notas;

    public CitaResponseDTO() {}

    public static CitaResponseDTO fromEntity(Cita c) {
        CitaResponseDTO dto = new CitaResponseDTO();
        dto.id             = c.getId();
        dto.pacienteId     = c.getPaciente().getId();
        dto.pacienteNombre = c.getPaciente().getNombre() + " " + c.getPaciente().getApellido();
        dto.doctorId       = c.getDoctor().getId();
        dto.doctorNombre   = "Dr. " + c.getDoctor().getNombre() + " " + c.getDoctor().getApellido();
        dto.fecha          = c.getFecha();
        dto.hora           = c.getHora();
        dto.estado         = c.getEstado().name();
        dto.motivo         = c.getMotivo();
        dto.notas          = c.getNotas();
        return dto;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getPacienteId() { return pacienteId; }
    public void setPacienteId(Long pacienteId) { this.pacienteId = pacienteId; }

    public String getPacienteNombre() { return pacienteNombre; }
    public void setPacienteNombre(String pacienteNombre) { this.pacienteNombre = pacienteNombre; }

    public Long getDoctorId() { return doctorId; }
    public void setDoctorId(Long doctorId) { this.doctorId = doctorId; }

    public String getDoctorNombre() { return doctorNombre; }
    public void setDoctorNombre(String doctorNombre) { this.doctorNombre = doctorNombre; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public LocalTime getHora() { return hora; }
    public void setHora(LocalTime hora) { this.hora = hora; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }

    public String getNotas() { return notas; }
    public void setNotas(String notas) { this.notas = notas; }
}