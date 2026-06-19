package com.programacionIV.api_clinica_backend;
import com.programacionIV.api_clinica_backend.dto.TurnoRequestDTO;
import com.programacionIV.api_clinica_backend.entity.Medico;
import com.programacionIV.api_clinica_backend.entity.Paciente;
import com.programacionIV.api_clinica_backend.entity.Turno;
import com.programacionIV.api_clinica_backend.repository.MedicoRepository;
import com.programacionIV.api_clinica_backend.repository.PacienteRepository;
import com.programacionIV.api_clinica_backend.repository.TurnoRepository;
import com.programacionIV.api_clinica_backend.service.TurnoService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.time.LocalDateTime;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TurnoServiceTest {
    @Mock private TurnoRepository turnoRepository;
    @Mock private PacienteRepository pacienteRepository;
    @Mock private MedicoRepository medicoRepository;

    @InjectMocks private TurnoService turnoService;

    @Test
    void crearTurno_deberiaGuardarCorrectamente() {
        Paciente paciente = new Paciente("Dante","cozzi","12345678","dante@mail.com","123456789");
        paciente.setId(1L);
        Medico medico = new Medico("Juan","Perez","MAT123");
        medico.setId(1L);

        when(pacienteRepository.findById(1L)).thenReturn(Optional.of(paciente));
        when(medicoRepository.findById(1L)).thenReturn(Optional.of(medico));
        when(turnoRepository.save(any(Turno.class))).thenAnswer(inv -> {
            Turno t = inv.getArgument(0);
            t.setId(1L);
            return t;
        });

        TurnoRequestDTO dto = new TurnoRequestDTO(1L,1L,LocalDateTime.now().plusDays(1),"Pendiente");
        var response = turnoService.crearTurno(dto);

        assertNotNull(response.getId());
        assertEquals("Pendiente", response.getEstado());
        assertEquals("Dante", response.getPacienteNombre());
    }

    @Test
    void cancelarTurno_deberiaCambiarEstado() {
        Turno turno = new Turno(LocalDateTime.now().plusDays(1),"Pendiente",null,null);
        turno.setId(1L);

        when(turnoRepository.findById(1L)).thenReturn(Optional.of(turno));

        turnoService.cancelarTurno(1L);

        assertEquals("Cancelado", turno.getEstado());
        verify(turnoRepository,times(1)).save(turno);
    }
}
