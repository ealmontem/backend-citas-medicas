package com.ealmonte.app.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO para un medicamento dentro de la receta de una consulta.
 * Se usa tanto para request (crear/actualizar) como para response.
 */
public class RecetaMedicamentoDTO {

    private Long id;

    @NotBlank(message = "El nombre del medicamento es obligatorio")
    @Size(max = 100, message = "Máximo 100 caracteres")
    private String medicamento;

    @Size(max = 50, message = "Máximo 50 caracteres")
    private String dosis;

    @Size(max = 50, message = "Máximo 50 caracteres")
    private String frecuencia;

    @Size(max = 50, message = "Máximo 50 caracteres")
    private String duracion;

    @Size(max = 1000, message = "Máximo 1000 caracteres")
    private String observaciones;

    public RecetaMedicamentoDTO() {}

    // ─── Getters y Setters ───────────────────────────────────────────────────

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getMedicamento() { return medicamento; }
    public void setMedicamento(String medicamento) { this.medicamento = medicamento; }

    public String getDosis() { return dosis; }
    public void setDosis(String dosis) { this.dosis = dosis; }

    public String getFrecuencia() { return frecuencia; }
    public void setFrecuencia(String frecuencia) { this.frecuencia = frecuencia; }

    public String getDuracion() { return duracion; }
    public void setDuracion(String duracion) { this.duracion = duracion; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
}
