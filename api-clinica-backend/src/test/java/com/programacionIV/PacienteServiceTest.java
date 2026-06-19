package com.programacionIV.api_clinica_backend;
import com.programacionIV.api_clinica_backend.dto.PacienteRequestDTO;
import com.programacionIV.api_clinica_backend.entity.Paciente;
import com.programacionIV.api_clinica_backend.repository.PacienteRepository;
import com.programacionIV.api_clinica_backend.service.PacienteService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PacienteServiceTest {
    @Mock
    private PacienteRepository pacienteRepository;

    @InjectMocks
    private PacienteService pacienteService;

    @Test
    void crearPaciente_deberiaGuardarCorrectamente() {
        PacienteRequestDTO dto = new PacienteRequestDTO("Dante", "cozzi", "12345678", "dante@mail.com", "123456789");
        Paciente paciente = new Paciente("Dante", "cozzi", "12345678", "dante@mail.com", "123456789");
        paciente.setId(1L);

        when(pacienteRepository.save(any(Paciente.class))).thenReturn(paciente);

        var response = pacienteService.crearPaciente(dto);

        assertNotNull(response.getId());
        assertEquals("Dante", response.getNombre());
        verify(pacienteRepository, times(1)).save(any(Paciente.class));
    }

    @Test
    void actualizarPaciente_deberiaModificarDatos() {
        Paciente paciente = new Paciente("Dante", "cozzi", "12345678", "dante@mail.com", "123456789");
        paciente.setId(1L);

        when(pacienteRepository.findById(1L)).thenReturn(Optional.of(paciente));
        when(pacienteRepository.save(any(Paciente.class))).thenReturn(paciente);

        PacienteRequestDTO dto = new PacienteRequestDTO("NuevoNombre", "NuevoApellido", "12345678", "nuevo@mail.com", "987654321");
        var response = pacienteService.actualizarPaciente(1L, dto);

        assertEquals("NuevoNombre", response.getNombre());
        assertEquals("nuevo@mail.com", response.getEmail());
    }
}
