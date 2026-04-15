package com.ealmonte.app.dto;

import com.ealmonte.app.model.Doctor;

public class DoctorResponseDTO {

    private Long id;
    private String nombre;
    private String apellido;
    private String nombreCompleto;
    private String cedula;
    private String email;
    private String telefono;
    private Long especialidadId;
    private String especialidadNombre;
    private boolean activo;

    public DoctorResponseDTO() {}

    /**
     * Mapeo centralizado de entidad a DTO.
     */
    public static DoctorResponseDTO fromEntity(Doctor d) {
        DoctorResponseDTO dto = new DoctorResponseDTO();
        dto.id                  = d.getId();
        dto.nombre              = d.getNombre();
        dto.apellido            = d.getApellido();
        dto.nombreCompleto      = d.getNombre() + " " + d.getApellido();
        dto.cedula              = d.getCedula();
        dto.email               = d.getEmail();
        dto.telefono            = d.getTelefono();
        dto.especialidadId      = d.getEspecialidad().getId();
        dto.especialidadNombre  = d.getEspecialidad().getNombre();
        dto.activo              = d.isActivo();
        return dto;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }

    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public Long getEspecialidadId() { return especialidadId; }
    public void setEspecialidadId(Long especialidadId) { this.especialidadId = especialidadId; }

    public String getEspecialidadNombre() { return especialidadNombre; }
    public void setEspecialidadNombre(String especialidadNombre) { this.especialidadNombre = especialidadNombre; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }
}
