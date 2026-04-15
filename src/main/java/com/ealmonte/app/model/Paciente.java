package com.ealmonte.app.model;

import jakarta.persistence.*;
import org.hibernate.annotations.SQLRestriction;

import java.time.LocalDate;
import java.time.Period;

/**
 * Entidad que representa un paciente en el sistema.
 * Se mapea a la tabla "pacientes" en la base de datos.
 *
 * @SQLRestriction garantiza que TODAS las consultas automáticas
 * de JPA filtren solo pacientes activos (activo = true).
 * Para consultar inactivos se requiere una @Query nativa explícita.
 */
@Entity
@Table(name = "pacientes")
@SQLRestriction("activo = true")
public class Paciente {

    /**
     * Identificador único del paciente.
     * Se genera automáticamente por la base de datos (AUTO_INCREMENT / SERIAL).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nombre del paciente. Campo obligatorio, máximo 100 caracteres.
     */
    @Column(nullable = false, length = 100)
    private String nombre;

    /**
     * Apellido del paciente. Campo obligatorio, máximo 100 caracteres.
     */
    @Column(nullable = false, length = 100)
    private String apellido;

    /**
     * Cédula de identidad. Debe ser única en el sistema.
     * Se usa para evitar registros duplicados.
     */
    @Column(nullable = false, unique = true, length = 20)
    private String cedula;

    /**
     * Fecha de nacimiento. Se usa para calcular la edad dinámicamente.
     * Se almacena como DATE en PostgreSQL.
     */
    @Column(name = "fecha_nacimiento", nullable = false)
    private LocalDate fechaNacimiento;

    /** Número de teléfono de contacto. Opcional. */
    @Column(length = 20)
    private String telefono;

    /** Correo electrónico del paciente. Opcional. */
    @Column(length = 150)
    private String email;

    /** Dirección de residencia del paciente. Opcional. */
    @Column(length = 250)
    private String direccion;

    /**
     * Género del paciente.
     * Se almacena como texto (MASCULINO, FEMENINO, OTRO) en la BD
     * gracias a @Enumerated(EnumType.STRING).
     */
    @Enumerated(EnumType.STRING)
    @Column(length = 10)
    private Genero genero;

    /**
     * Tipo de sangre del paciente (ej: A+, O-, B+).
     * Opcional, máximo 5 caracteres.
     */
    @Column(name = "tipo_sangre", length = 5)
    private String tipoSangre;

    /**
     * Indica si el paciente está activo en el sistema.
     * Cuando se "elimina" un paciente, este campo se pone en false (Soft Delete).
     * Por defecto es true al crear un nuevo paciente.
     */
    @Column(nullable = false)
    private Boolean activo = true;

    /**
     * Enum para los valores permitidos de género.
     */
    public enum Genero {
        MASCULINO, FEMENINO, OTRO
    }

    /** Constructor vacío requerido por JPA. */
    public Paciente() {}

    /**
     * Calcula la edad actual del paciente en años
     * a partir de su fecha de nacimiento.
     * Retorna 0 si la fecha de nacimiento es nula.
     */
    public int getEdad() {
        if (fechaNacimiento == null) return 0;
        return Period.between(fechaNacimiento, LocalDate.now()).getYears();
    }

    /**
     * Retorna el nombre completo del paciente
     * concatenando nombre y apellido.
     */
    public String getNombreCompleto() {
        return nombre + " " + apellido;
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

    public Genero getGenero() { return genero; }
    public void setGenero(Genero genero) { this.genero = genero; }

    public String getTipoSangre() { return tipoSangre; }
    public void setTipoSangre(String tipoSangre) { this.tipoSangre = tipoSangre; }

    public Boolean getActivo() { return activo; }
    public void setActivo(Boolean activo) { this.activo = activo; }
}