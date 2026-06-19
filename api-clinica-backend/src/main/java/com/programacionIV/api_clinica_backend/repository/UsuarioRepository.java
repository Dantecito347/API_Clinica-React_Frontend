package com.programacionIV.api_clinica_backend.repository;
import com.programacionIV.api_clinica_backend.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long>{
    Usuario findByEmail(String email);
    Usuario findByNombre(String nombre);
}
