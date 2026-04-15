package com.ealmonte.app.dto;

import com.ealmonte.app.model.Paciente;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

/**
 * DTO (Data Transfer Object) para recibir datos del cliente
 * al crear o actualizar un paciente.
 *
 * Ventajas de usar DTO en lugar de la entidad directamente:
 * - Evita exponer campos internos (como "activo") al cliente
 * - Permite validar los datos antes de procesarlos
 * - Desacopla la API del modelo de base de datos
 *
 * Se usa en:
 *   POST /api/pacientes        → crear paciente
 *   PUT  /api/pacientes/{id}   → actualizar paciente
 */
public class PacienteRequestDTO {

    /**
     * Nombre del paciente.
     * @NotBlank valida que no sea nulo ni vacío (ni solo espacios).
     * @Size limita la longitud máxima a 100 caracteres.
     */
    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100, message = "El nombre no puede superar 100 caracteres")
    private String nombre;

    /**
     * Apellido del paciente.
     * Mismas validaciones que el nombre.
     */
    @NotBlank(message = "El apellido es obligatorio")
    @Size(max = 100, message = "El apellido no puede superar 100 caracteres")
    private String apellido;

    /**
     * Cédula de identidad del paciente.
     * Debe ser única en el sistema — se valida en el Service.
     */
    @NotBlank(message = "La cédula es obligatoria")
    @Size(max = 20, message = "La cédula no puede superar 20 caracteres")
    private String cedula;

    /**
     * Fecha de nacimiento del paciente.
     * @NotNull valida que no sea nula.
     * @Past valida que sea una fecha en el pasado.
     */
    @NotNull(message = "La fecha de nacimiento es obligatoria")
    @Past(message = "La fecha de nacimiento debe ser una fecha pasada")
    private LocalDate fechaNacimiento;

    /**
     * Número de teléfono. Opcional.
     * @Pattern valida que solo contenga números, espacios, guiones y el signo +.
     */
    @Pattern(regexp = "^[0-9\\s\\-\\+]{7,20}$",
            message = "El teléfono debe tener entre 7 y 20 caracteres numéricos")
    private String telefono;

    /**
     * Correo electrónico. Opcional.
     * @Email valida el formato estándar de email.
     */
    @Email(message = "El email no tiene un formato válido")
    @Size(max = 150, message = "El email no puede superar 150 caracteres")
    private String email;

    /**
     * Dirección de residencia. Opcional.
     */
    @Size(max = 250, message = "La dirección no puede superar 250 caracteres")
    private String direccion;

    /**
     * Género del paciente.
     * Valores permitidos: MASCULINO, FEMENINO, OTRO.
     * La conversión del String al Enum la hace Spring automáticamente.
     */
    private Paciente.Genero genero;

    /**
     * Tipo de sangre (ej: A+, O-, B+). Opcional.
     */
    @Size(max = 5, message = "El tipo de sangre no puede superar 5 caracteres")
    private String tipoSangre;

    // ─────────────────────────────────────────
    // Getters y Setters
    // ─────────────────────────────────────────

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }

    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(LocalDate fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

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
}