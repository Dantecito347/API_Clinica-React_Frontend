package com.programacionIV.api_clinica_backend.repository;
import com.programacionIV.api_clinica_backend.entity.Turno;
import com.programacionIV.api_clinica_backend.entity.Paciente;
import com.programacionIV.api_clinica_backend.entity.Medico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TurnoRepository extends JpaRepository<Turno,Long>{
    List<Turno> findByPaciente(Paciente paciente);
    List<Turno> findByMedico(Medico medico);
    List<Turno> findByPacienteAndFechaHora(Paciente paciente, LocalDateTime fechaHora);
    @Query("SELECT t FROM Turno t WHERE t.medico.id = :medico AND t.estado = 'Confirmado' ")
    List<Turno> findByTurnosConfirmadosporMedico(Long medico);
    List<Turno> findByFechaHoraAfter(LocalDateTime fechaHora);
}
