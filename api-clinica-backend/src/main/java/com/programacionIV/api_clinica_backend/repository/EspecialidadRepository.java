package com.programacionIV.api_clinica_backend.repository;
import com.programacionIV.api_clinica_backend.entity.Especialidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EspecialidadRepository extends JpaRepository<Especialidad, Long> {
    Especialidad findByNombre(String nombre);
    List<Especialidad> findByNombreContainingIgnoreCase(String nombre);
}
