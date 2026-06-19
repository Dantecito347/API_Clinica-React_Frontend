package com.programacionIV.api_clinica_backend.service;
import com.programacionIV.api_clinica_backend.dto.EspecialidadRequestDTO;
import com.programacionIV.api_clinica_backend.dto.EspecialidadResponseDTO;
import com.programacionIV.api_clinica_backend.entity.Especialidad;
import com.programacionIV.api_clinica_backend.repository.EspecialidadRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EspecialidadService {

    private final EspecialidadRepository especialidadRepository;

    @Autowired
    public EspecialidadService(EspecialidadRepository especialidadRepository) {
        this.especialidadRepository = especialidadRepository;
    }

    public EspecialidadResponseDTO crearEspecialidad(EspecialidadRequestDTO dto) {
        if (especialidadRepository.findByNombre(dto.getNombre()) != null) {
            throw new IllegalArgumentException("La especialidad ya existe");
        }
        Especialidad especialidad = new Especialidad();
        especialidad.setNombre(dto.getNombre());
        Especialidad guardada = especialidadRepository.save(especialidad);
        return new EspecialidadResponseDTO(guardada.getId(), guardada.getNombre());
    }

    public List<EspecialidadResponseDTO> listarEspecialidades() {
        return especialidadRepository.findAll()
                .stream()
                .map(e -> new EspecialidadResponseDTO(e.getId(), e.getNombre()))
                .collect(Collectors.toList());
    }

    public EspecialidadResponseDTO buscarPorNombre(String nombre) {
        Especialidad especialidad = especialidadRepository.findByNombre(nombre);
        if (especialidad == null) {
            return null;
        }
        return new EspecialidadResponseDTO(especialidad.getId(), especialidad.getNombre());
    }

    public EspecialidadResponseDTO actualizarEspecialidad(Long id, EspecialidadRequestDTO dto) {
        Especialidad especialidad = especialidadRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Especialidad no encontrada"));
        especialidad.setNombre(dto.getNombre());
        Especialidad actualizada = especialidadRepository.save(especialidad);
        return new EspecialidadResponseDTO(actualizada.getId(), actualizada.getNombre());
    }

    public void eliminarEspecialidad(Long id) {
        if (!especialidadRepository.existsById(id)) {
            throw new IllegalArgumentException("Especialidad no encontrada");
        }
        especialidadRepository.deleteById(id);
    }
}
