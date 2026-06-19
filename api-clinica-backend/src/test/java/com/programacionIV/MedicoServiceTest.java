package com.programacionIV.api_clinica_backend;
import com.programacionIV.api_clinica_backend.dto.MedicoRequestDTO;
import com.programacionIV.api_clinica_backend.entity.Medico;
import com.programacionIV.api_clinica_backend.repository.MedicoRepository;
import com.programacionIV.api_clinica_backend.service.MedicoService;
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
public class MedicoServiceTest {
    @Mock private MedicoRepository medicoRepository;
    @InjectMocks private MedicoService medicoService;

    @Test
    void crearMedico_deberiaGuardarCorrectamente() {
        MedicoRequestDTO dto = new MedicoRequestDTO("Juan","Perez","MAT123");
        Medico medico = new Medico("Juan","Perez","MAT123");
        medico.setId(1L);

        when(medicoRepository.save(any(Medico.class))).thenReturn(medico);

        var response = medicoService.crearMedico(dto);

        assertNotNull(response.getId());
        assertEquals("Juan", response.getNombre());
        verify(medicoRepository,times(1)).save(any(Medico.class));
    }

    @Test
    void actualizarMedico_deberiaModificarDatos() {
        Medico medico = new Medico("Juan","Perez","MAT123");
        medico.setId(1L);

        when(medicoRepository.findById(1L)).thenReturn(Optional.of(medico));
        when(medicoRepository.save(any(Medico.class))).thenReturn(medico);

        MedicoRequestDTO dto = new MedicoRequestDTO("Carlos","Lopez","MAT999");
        var response = medicoService.actualizarMedico(1L,dto);

        assertEquals("Carlos", response.getNombre());
        assertEquals("MAT999", response.getMatricula());
    }
}