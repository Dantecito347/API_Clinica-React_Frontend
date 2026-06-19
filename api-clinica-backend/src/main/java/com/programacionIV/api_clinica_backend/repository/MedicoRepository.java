package com.programacionIV.api_clinica_backend.repository;
import com.programacionIV.api_clinica_backend.entity.Medico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MedicoRepository extends JpaRepository<Medico,Long> {
    Medico findByMatricula(String matricula);
    List<Medico> findByApellidoContainingIgnoreCase(String apellido);
    List<Medico> findByEspecialidadNombre(String nombre);
}
