import com.programacionIV.api_clinica_backend.dto.TurnoRequestDTO;
import com.programacionIV.api_clinica_backend.dto.TurnoResponseDTO;
import com.programacionIV.api_clinica_backend.entity.Turno;
import com.programacionIV.api_clinica_backend.entity.Paciente;
import com.programacionIV.api_clinica_backend.entity.Medico;
import com.programacionIV.api_clinica_backend.repository.TurnoRepository;
import com.programacionIV.api_clinica_backend.repository.PacienteRepository;
import com.programacionIV.api_clinica_backend.repository.MedicoRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TurnoService {
    @Autowired
    private TurnoRepository turnoRepository;
    @Autowired
    private PacienteRepository pacienteRepository;
    @Autowired
    private MedicoRepository medicoRepository;

    public TurnoResponseDTO crearTurno(TurnoRequestDTO dto) {
        if (dto.getFechaHora().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("No se pueden crear turnos en fechas pasadas");
        }

        Paciente paciente = pacienteRepository.findById(dto.getPacienteId())
        .orElseThrow(() -> new IllegalArgumentException("Paciente no encontrado"));
        Medico medico = medicoRepository.findById(dto.getMedicoId())
        .orElseThrow(() -> new IllegalArgumentException("Medico no encontrado"));
        Turno turno = new Turno(dto.getFechaHora(), dto.getEstado(), paciente, medico);
        Turno guardado = turnoRepository.save(turno);

        return new TurnoResponseDTO(
                guardado.getId(),
                guardado.getFechaHora(),
                guardado.getEstado(),
                guardado.getPaciente().getNombre(),
                guardado.getMedico().getNombre()
        );
    }

    public List<TurnoResponseDTO> listarTurnos() {
        return turnoRepository.findAll()
                .stream()
                .map(t -> new TurnoResponseDTO(
                        t.getId(),
                        t.getFechaHora(),
                        t.getEstado(),
                        t.getPaciente().getNombre(),
                        t.getMedico().getNombre()
                ))
                .collect(Collectors.toList());
    }

    public List<TurnoResponseDTO> turnosConfirmadosPorMedico(Long medicoId) {
        return turnoRepository.findTurnosConfirmadosPorMedico(medicoId)
                .stream()
                .map(t -> new TurnoResponseDTO(
                        t.getId(),
                        t.getFechaHora(),
                        t.getEstado(),
                        t.getPaciente().getNombre(),
                        t.getMedico().getNombre()
                ))
                .collect(Collectors.toList());
    }

    public TurnoResponseDTO actualizarTurno(Long id, TurnoRequestDTO dto) {
        Turno turno = turnoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Turno no encontrado"));

        if (dto.getFechaHora().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("No se pueden asignar turnos en fechas pasadas");
        }

        turno.setFechaHora(dto.getFechaHora());
        turno.setEstado(dto.getEstado());

        Paciente paciente = pacienteRepository.findById(dto.getPacienteId())
        .orElseThrow(() -> new IllegalArgumentException("Paciente no encontrado"));
        Medico medico = medicoRepository.findById(dto.getMedicoId())
        .orElseThrow(() -> new IllegalArgumentException("Medico no encontrado"));

        turno.setPaciente(paciente);
        turno.setMedico(medico);

        Turno actualizado = turnoRepository.save(turno);
        return new TurnoResponseDTO(
                actualizado.getId(),
                actualizado.getFechaHora(),
                actualizado.getEstado(),
                actualizado.getPaciente().getNombre(),
                actualizado.getMedico().getNombre()
        );
    }

    public void cancelarTurno(Long id) {
        Turno turno = turnoRepository.findById(id)
        .orElseThrow(() -> new IllegalArgumentException("Turno no encontrado"));
        turno.setEstado("Cancelado");
        turnoRepository.save(turno);
    }
}


