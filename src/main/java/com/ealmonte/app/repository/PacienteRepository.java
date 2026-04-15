package com.ealmonte.app.repository;

import com.ealmonte.app.model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio JPA para la entidad Paciente.
 *
 * Extiende JpaRepository para heredar operaciones CRUD estándar:
 * save(), findById(), findAll(), deleteById(), count(), etc.
 *
 * IMPORTANTE: Debido a @SQLRestriction("activo = true") en la entidad,
 * TODOS los métodos de JpaRepository y los métodos derivados aquí
 * filtran automáticamente solo pacientes activos.
 *
 * Para acceder a pacientes inactivos se usan @Query nativas
 * que saltan dicha restricción.
 */
@Repository
public interface PacienteRepository extends JpaRepository<Paciente, Long> {

    /**
     * Busca un paciente activo por su número de cédula.
     *
     * @SQLRestriction ya garantiza que solo retorne activos.
     * Retorna Optional vacío si no existe o está inactivo.
     *
     * Uso típico: validar si una cédula ya está registrada.
     *
     * @param cedula número de cédula a buscar
     * @return Optional con el paciente si existe
     */
    Optional<Paciente> findByCedula(String cedula);

    /**
     * Verifica si ya existe un paciente activo con la cédula dada.
     *
     * Uso típico: validación antes de crear un nuevo paciente
     * para evitar cédulas duplicadas.
     *
     * @param cedula número de cédula a verificar
     * @return true si ya existe, false si no
     */
    boolean existsByCedula(String cedula);

    /**
     * Busca pacientes cuyo nombre, apellido o cédula
     * contengan el término de búsqueda (case-insensitive).
     *
     * Solo retorna pacientes activos gracias a @SQLRestriction.
     *
     * Los paréntesis son importantes para que el filtro
     * aplique correctamente sobre todos los OR.
     *
     * @param termino texto a buscar
     * @return lista de pacientes que coinciden
     */
    @Query("""
            SELECT p FROM Paciente p
            WHERE (LOWER(p.nombre)   LIKE LOWER(CONCAT('%', :termino, '%'))
               OR  LOWER(p.apellido) LIKE LOWER(CONCAT('%', :termino, '%'))
               OR  p.cedula          LIKE CONCAT('%', :termino, '%'))
            """)
    List<Paciente> buscarPorTermino(@Param("termino") String termino);

    /**
     * Retorna todos los pacientes con activo = false.
     *
     * Usa @Query nativa (SQL puro) para saltar el @SQLRestriction
     * que filtra automáticamente los inactivos en consultas JPQL.
     *
     * Uso típico: vista de pacientes inactivos con opción de reactivar.
     *
     * @return lista de pacientes inactivos
     */
    @Query(value = "SELECT * FROM pacientes WHERE activo = false", nativeQuery = true)
    List<Paciente> findInactivos();

    /**
     * Cuenta cuántos pacientes están inactivos en el sistema.
     *
     * Usa @Query nativa para saltar el @SQLRestriction.
     *
     * Uso típico: mostrar estadísticas en el dashboard.
     *
     * @return total de pacientes inactivos
     */
    @Query(value = "SELECT COUNT(*) FROM pacientes WHERE activo = false", nativeQuery = true)
    long countInactivos();
}