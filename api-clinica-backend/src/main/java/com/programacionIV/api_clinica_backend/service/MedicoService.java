package com.programacionIV.api_clinica_backend.service;
import com.programacionIV.api_clinica_backend.MedicoRequestDTO;
import com.programacionIV.api_clinica_backend.MedicoResponseDTO;
import com.programacionIV.api_clinica_backend.entity.Medico;
import com.programacionIV.api_clinica_backend.repository.MedicoRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MedicoService{
     @Autowired
     private MedicoRepository medicoRepository;

     public MedicoResponseDTO crearMedico(MedicoRequest dto){
           Medico medico = newMedico();
           medico.setNombre(dto.getNombre());
           medio.setApellido(dto.getApellido());
           medio.setMatricula(dto.getMatricula());
           Medico guardado = medicoRepository.save(medico);
           return new MedicoResponseDTO(
            guardado.getId(),
            guardado.getNombre(),
            guardado.getApellido(),
            guardado.getMatricula()
           );
        }

        public List<MedicoResponseDTO> listarMedicos(){
           return medicoRepository.findAll()
           .stream()
           .map(m -> new MedicoResponseDTO(
                        m.getId(),
                        m.getNombre(),
                        m.getApellido(),
                        m.getMatricula()
                ))
                .collect(Collectors.toList());
        }

        public MedicoResponseDTO buscarPorMatricula(String matricula) {
        Medico medico = medicoRepository.findByMatricula(matricula);
        if (medico == null) return null;
        return new MedicoResponseDTO(
                medico.getId(),
                medico.getNombre(),
                medico.getApellido(),
                medico.getMatricula()
            );
        }

         public MedicoResponseDTO actualizarMedico(Long id, MedicoRequestDTO dto) {
                Medico medico = medicoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Médico no encontrado"));
                medico.setNombre(dto.getNombre());
                medico.setApellido(dto.getApellido());
                medico.setMatricula(dto.getMatricula());
                Medico actualizado = medicoRepository.save(medico);
                return new MedicoResponseDTO(
                actualizado.getId(),
                actualizado.getNombre(),
                actualizado.getApellido(),
                actualizado.getMatricula()
            );
        }

         public void eliminarMedico(Long id) {
                if (!medicoRepository.existsById(id)) {
                throw new IllegalArgumentException("Médico no encontrado");
            }
            medicoRepository.deleteById(id);
    }
}