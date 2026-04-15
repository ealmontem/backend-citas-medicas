package com.ealmonte.app.dto;

import com.ealmonte.app.model.Paciente;

import java.time.LocalDate;

/**
 * DTO para enviar datos del paciente hacia el cliente.
 *
 * Ventajas de usar DTO de respuesta en lugar de la entidad:
 * - Controlamos exactamente qué campos exponemos en la API
 * - Podemos agregar campos calculados (edad, nombreCompleto)
 * - Evitamos exponer detalles internos de la BD
 *
 * Se usa en todos los endpoints que retornan datos de pacientes:
 *   GET  /api/pacientes
 *   GET  /api/pacientes/{id}
 *   POST /api/pacientes
 *   PUT  /api/pacientes/{id}
 *   GET  /api/pacientes/inactivos
 *   GET  /api/pacientes/buscar
 */
public class PacienteResponseDTO {

    /** ID del paciente generado por la base de datos. */
    private Long id;

    /** Nombre del paciente. */
    private String nombre;

    /** Apellido del paciente. */
    private String apellido;

    /**
     * Nombre completo calculado: nombre + apellido.
     * Se calcula desde la entidad, no se almacena en BD.
     */
    private String nombreCompleto;

    /** Cédula de identidad. */
    private String cedula;

    /** Fecha de nacimiento. */
    private LocalDate fechaNacimiento;

    /**
     * Edad calculada dinámicamente a partir de fechaNacimiento.
     * Se calcula desde la entidad, no se almacena en BD.
     */
    private int edad;

    /** Teléfono de contacto. */
    private String telefono;

    /** Correo electrónico. */
    private String email;

    /** Dirección de residencia. */
    private String direccion;

    /** Género: MASCULINO, FEMENINO u OTRO. */
    private Paciente.Genero genero;

    /** Tipo de sangre (ej: A+, O-, B+). */
    private String tipoSangre;

    /**
     * Estado del paciente en el sistema.
     * true = activo, false = inactivo (soft deleted).
     * Se incluye en la respuesta para que el frontend
     * pueda mostrar el estado visualmente.
     */
    private Boolean activo;

    // ─────────────────────────────────────────
    // Constructor estático de conversión
    // ─────────────────────────────────────────

    /**
     * Convierte una entidad Paciente en un PacienteResponseDTO.
     *
     * Patrón de fábrica estático: evita lógica de mapeo
     * dispersa en el código y centraliza la conversión aquí.
     *
     * Uso en el Service:
     *   return PacienteResponseDTO.fromEntity(paciente);
     *
     * @param p entidad Paciente obtenida de la BD
     * @return DTO listo para enviar al cliente
     */
    public static PacienteResponseDTO fromEntity(Paciente p) {
        PacienteResponseDTO dto = new PacienteResponseDTO();
        dto.id             = p.getId();
        dto.nombre         = p.getNombre();
        dto.apellido       = p.getApellido();
        dto.nombreCompleto = p.getNombreCompleto();
        dto.cedula         = p.getCedula();
        dto.fechaNacimiento = p.getFechaNacimiento();
        dto.edad           = p.getEdad();
        dto.telefono       = p.getTelefono();
        dto.email          = p.getEmail();
        dto.direccion      = p.getDireccion();
        dto.genero         = p.getGenero();
        dto.tipoSangre     = p.getTipoSangre();
        dto.activo         = p.getActivo();
        return dto;
    }

    // ─────────────────────────────────────────
    // Getters y Setters
    // ─────────────────────────────────────────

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

    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(LocalDate fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public Paciente.Genero getGenero() { return genero; }
    public void setGenero(Paciente.Genero genero) { this.genero = genero; }

    public String getTipoSangre() { return tipoSangre; }
    public void setTipoSangre(String tipoSangre) { this.tipoSangre = tipoSangre; }

    public Boolean getActivo() { return activo; }
    public void setActivo(Boolean activo) { this.activo = activo; }
}