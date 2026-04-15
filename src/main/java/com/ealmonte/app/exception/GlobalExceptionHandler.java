package com.ealmonte.app.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * Manejador global de excepciones para toda la API.
 *
 * @RestControllerAdvice intercepta todas las excepciones lanzadas
 * en cualquier Controller y retorna respuestas JSON consistentes
 * en lugar de páginas de error HTML por defecto de Spring.
 *
 * Todas las respuestas de error siguen esta estructura:
 * {
 *   "timestamp": "2025-01-15T10:30:00",
 *   "status": 404,
 *   "error": "descripción del error",
 *   "mensaje": "detalle del error"
 * }
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Maneja el caso en que un recurso no fue encontrado en la BD.
     * Retorna HTTP 404 Not Found.
     *
     * Se activa cuando el Service lanza ResourceNotFoundException.
     * Ejemplo: buscar un paciente con ID que no existe.
     *
     * @param ex excepción capturada
     * @return ResponseEntity con detalle del error y status 404
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleResourceNotFound(ResourceNotFoundException ex) {
        return buildResponse(HttpStatus.NOT_FOUND, "Recurso no encontrado", ex.getMessage());
    }

    /**
     * Maneja violaciones de reglas de negocio.
     * Retorna HTTP 409 Conflict.
     *
     * Se activa cuando el Service lanza IllegalArgumentException.
     * Ejemplo: intentar registrar un paciente con una cédula ya existente.
     *
     * @param ex excepción capturada
     * @return ResponseEntity con detalle del error y status 409
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>> handleIllegalArgument(IllegalArgumentException ex) {
        return buildResponse(HttpStatus.CONFLICT, "Operación no permitida", ex.getMessage());
    }

    /**
     * Maneja errores de validación de los DTOs.
     * Retorna HTTP 400 Bad Request.
     *
     * Se activa cuando un @RequestBody anotado con @Valid
     * no cumple las validaciones (ej: @NotBlank, @Email, @NotNull).
     *
     * La respuesta incluye un mapa con cada campo inválido
     * y su mensaje de error correspondiente:
     * {
     *   "errores": {
     *     "nombre": "El nombre es obligatorio",
     *     "email": "El email no tiene formato válido"
     *   }
     * }
     *
     * @param ex excepción capturada con los errores de validación
     * @return ResponseEntity con mapa de errores por campo y status 400
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationErrors(MethodArgumentNotValidException ex) {

        // Recorre todos los errores de validación y los agrupa por campo
        Map<String, String> erroresPorCampo = new HashMap<>();
        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            erroresPorCampo.put(error.getField(), error.getDefaultMessage());
        }

        Map<String, Object> response = new HashMap<>();
        response.put("timestamp", LocalDateTime.now());
        response.put("status", HttpStatus.BAD_REQUEST.value());
        response.put("error", "Error de validación");
        response.put("errores", erroresPorCampo);

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    /**
     * Maneja cualquier excepción no controlada explícitamente.
     * Retorna HTTP 500 Internal Server Error.
     *
     * Actúa como red de seguridad para errores inesperados
     * evitando que Spring exponga stack traces al cliente.
     *
     * @param ex excepción capturada
     * @return ResponseEntity con mensaje genérico y status 500
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGenericException(Exception ex) {
        return buildResponse(HttpStatus.INTERNAL_SERVER_ERROR, "Error interno del servidor", ex.getMessage());
    }

    /**
     * Método utilitario privado que construye la estructura
     * estándar de respuesta de error para toda la API.
     *
     * @param status  código HTTP a retornar
     * @param error   descripción corta del tipo de error
     * @param mensaje detalle específico del error
     * @return ResponseEntity con el mapa de error estructurado
     */
    private ResponseEntity<Map<String, Object>> buildResponse(HttpStatus status, String error, String mensaje) {
        Map<String, Object> response = new HashMap<>();
        response.put("timestamp", LocalDateTime.now());
        response.put("status", status.value());
        response.put("error", error);
        response.put("mensaje", mensaje);
        return new ResponseEntity<>(response, status);
    }
}