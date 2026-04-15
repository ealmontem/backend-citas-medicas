package com.ealmonte.app.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Excepción lanzada cuando un recurso solicitado no existe en la base de datos.
 *
 * @ResponseStatus(HttpStatus.NOT_FOUND) hace que Spring retorne
 * automáticamente un HTTP 404 cuando esta excepción es lanzada.
 *
 * Ejemplo de uso en el Service:
 *   throw new ResourceNotFoundException("Paciente", "id", 5L);
 *   → mensaje: "Paciente no encontrado con id: 5"
 */
@ResponseStatus(HttpStatus.NOT_FOUND)
public class ResourceNotFoundException extends RuntimeException {

    /**
     * Constructor que construye un mensaje descriptivo del recurso no encontrado.
     *
     * @param recurso   nombre de la entidad (ej: "Paciente", "Doctor")
     * @param campo     campo por el que se buscó (ej: "id", "cedula")
     * @param valor     valor que no se encontró (ej: 5, "001-000001-1")
     */
    public ResourceNotFoundException(String recurso, String campo, Object valor) {
        super(recurso + " no encontrado con " + campo + ": " + valor);
    }
}