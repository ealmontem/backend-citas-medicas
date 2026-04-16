package com.ealmonte.app.repository;

import com.ealmonte.app.model.Consulta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ConsultaRepository extends JpaRepository<Consulta, Long> {

    // Busca la consulta asociada a una cita específica
    Optional<Consulta> findByCitaId(Long citaId);

    // Historial de consultas de un paciente
    List<Consulta> findByPacienteIdOrderByFechaRegistroDesc(Long pacienteId);

    // Consultas atendidas por un doctor
    List<Consulta> findByDoctorIdOrderByFechaRegistroDesc(Long doctorId);

    // Verifica si ya existe una consulta para una cita
    boolean existsByCitaId(Long citaId);
}
