package com.programacionIV.api_clinica_backend;
import com.programacionIV.api_clinica_backend.controller.EspecialidadController;
import com.programacionIV.api_clinica_backend.dto.EspecialidadRequestDTO;
import com.programacionIV.api_clinica_backend.dto.EspecialidadResponseDTO;
import com.programacionIV.api_clinica_backend.service.EspecialidadService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class EspecialidadControllerTest {
    @Test
    void crearEspecialidad_deberiaRetornarEspecialidad() {
        EspecialidadService service = mock(EspecialidadService.class);
        EspecialidadController controller = new EspecialidadController(service);
        EspecialidadRequestDTO dto = new EspecialidadRequestDTO("Cardiología");
        EspecialidadResponseDTO responseDTO = new EspecialidadResponseDTO(1L, "Cardiología");

        when(service.crearEspecialidad(dto)).thenReturn(responseDTO);

        var response = controller.crearEspecialidad(dto);

        assertEquals("Cardiología", response.getNombre());
        assertNotNull(response.getId());
    }
}