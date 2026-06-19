package com.programacionIV.api_clinica_backend.service;
import com.programacionIV.api_clinica_backend.PacienteRequestDTO;
import com.programacionIV.api_clinica_backend.PacienteResponseDTO;
import com.programacionIV.api_clinica_backend.entity.Paciente;
import com.programacionIV.api_clinica_backend.repository.PacienteRepositoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PacienteService {
    @Autowired
    private PacienteRepository pacienteRepository;

    public PacienteResponseDTO crearPaciente(PacienteRequestDTO dto) {
        Paciente paciente = new Paciente();
        paciente.setNombre(dto.getNombre());
        paciente.setApellido(dto.getApellido());
        paciente.setDni(dto.getDni());
        paciente.setEmail(dto.getEmail());
        paciente.setTelefono(dto.getTelefono());
        Paciente guardado = pacienteRepository.save(paciente);
        return new PacienteResponseDTO(
                guardado.getId(),
                guardado.getNombre(),
                guardado.getApellido(),
                guardado.getDni(),
                guardado.getEmail(),
                guardado.getTelefono()
        );
    }

    public List<PacienteResponseDTO> listarPacientes() {
        return pacienteRepository.findAll()
                .stream()
                .map(p -> new PacienteResponseDTO(
                        p.getId(),
                        p.getNombre(),
                        p.getApellido(),
                        p.getDni(),
                        p.getEmail(),
                        p.getTelefono()
                ))
                .collect(Collectors.toList());
    }

    public PacienteResponseDTO buscarPorDni(String dni) {
        Paciente paciente = pacienteRepository.findByDni(dni);
        if (paciente == null) return null;
        return new PacienteResponseDTO(
                paciente.getId(),
                paciente.getNombre(),
                paciente.getApellido(),
                paciente.getDni(),
                paciente.getEmail(),
                paciente.getTelefono()
        );
    }

     public PacienteResponseDTO actualizarPaciente(Long id, PacienteRequestDTO dto) {
        Paciente paciente = pacienteRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Paciente no encontrado"));
                paciente.setNombre(dto.getNombre());
                paciente.setApellido(dto.getApellido());
                paciente.setDni(dto.getDni());
                paciente.setEmail(dto.getEmail());
                paciente.setTelefono(dto.getTelefono());
                Paciente actualizado = pacienteRepository.save(paciente);
                
                return new PacienteResponseDTO(
                actualizado.getId(),
                actualizado.getNombre(),
                actualizado.getApellido(),
                actualizado.getDni(),
                actualizado.getEmail(),
                actualizado.getTelefono()
        );
    }

    public void eliminarPaciente(Long id) {
        if (!pacienteRepository.existsById(id)) {
            throw new IllegalArgumentException("Paciente no encontrado");
        }
        pacienteRepository.deleteById(id);
    }
}