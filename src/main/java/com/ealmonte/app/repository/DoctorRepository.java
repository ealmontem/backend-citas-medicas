package com.ealmonte.app.repository;

import com.ealmonte.app.model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    /**
     * Busca doctores activos por nombre, apellido o cédula.
     * @SQLRestriction aplica automáticamente — solo activos.
     */
    @Query("""
        SELECT d FROM Doctor d
        WHERE LOWER(d.nombre)   LIKE LOWER(CONCAT('%', :termino, '%'))
           OR LOWER(d.apellido) LIKE LOWER(CONCAT('%', :termino, '%'))
           OR LOWER(d.cedula)   LIKE LOWER(CONCAT('%', :termino, '%'))
    """)
    List<Doctor> buscarActivos(@Param("termino") String termino);

    /**
     * Lista doctores inactivos usando query nativa
     * para saltar @SQLRestriction("activo = true").
     */
    @Query(value = "SELECT * FROM doctores WHERE activo = false", nativeQuery = true)
    List<Doctor> findAllInactivos();
}
