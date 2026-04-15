package com.ealmonte.app.repository;

import com.ealmonte.app.model.Especialidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EspecialidadRepository extends JpaRepository<Especialidad, Long> {

    /**
     * Busca especialidades activas por nombre.
     * @SQLRestriction aplica automáticamente — solo activas.
     */
    @Query("""
        SELECT e FROM Especialidad e
        WHERE LOWER(e.nombre) LIKE LOWER(CONCAT('%', :termino, '%'))
    """)
    List<Especialidad> buscarActivas(@Param("termino") String termino);

    /**
     * Lista especialidades inactivas usando query nativa
     * para saltar @SQLRestriction("activo = true").
     */
    @Query(value = "SELECT * FROM especialidades WHERE activo = false", nativeQuery = true)
    List<Especialidad> findAllInactivas();
}
