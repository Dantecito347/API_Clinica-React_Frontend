package com.programacionIV.api_clinica_backend;
import com.programacionIV.api_clinica_backend.dto.EspecialidadRequestDTO;
import com.programacionIV.api_clinica_backend.entity.Especialidad;
import com.programacionIV.api_clinica_backend.repository.EspecialidadRepository;
import com.programacionIV.api_clinica_backend.service.EspecialidadService;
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
public class EspecialidadServiceTest {
    @Mock private EspecialidadRepository especialidadRepository;
    @InjectMocks private EspecialidadService especialidadService;

    @Test
    void crearEspecialidad_deberiaGuardarCorrectamente() {
        EspecialidadRequestDTO dto = new EspecialidadRequestDTO("Cardiología");
        Especialidad especialidad = new Especialidad("Cardiología");
        especialidad.setId(1L);

        when(especialidadRepository.save(any(Especialidad.class))).thenReturn(especialidad);

        var response = especialidadService.crearEspecialidad(dto);

        assertNotNull(response.getId());
        assertEquals("Cardiología", response.getNombre());
        verify(especialidadRepository,times(1)).save(any(Especialidad.class));
    }

    @Test
    void actualizarEspecialidad_deberiaModificarDatos() {
        Especialidad especialidad = new Especialidad("Cardiología");
        especialidad.setId(1L);

        when(especialidadRepository.findById(1L)).thenReturn(Optional.of(especialidad));
        when(especialidadRepository.save(any(Especialidad.class))).thenReturn(especialidad);

        EspecialidadRequestDTO dto = new EspecialidadRequestDTO("Neurología");
        var response = especialidadService.actualizarEspecialidad(1L,dto);

        assertEquals("Neurología", response.getNombre());
    }
}

