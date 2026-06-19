package com.programacionIV.api_clinica_backend;
import com.programacionIV.api_clinica_backend.controller.TurnoController;
import com.programacionIV.api_clinica_backend.dto.TurnoRequestDTO;
import com.programacionIV.api_clinica_backend.dto.TurnoResponseDTO;
import com.programacionIV.api_clinica_backend.service.TurnoService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import java.time.LocalDateTime;

class TurnoControllerTest {
    
    @Test
    void crearTurno_deberiaRetornarTurno() {
        TurnoService service = mock(TurnoService.class);
        TurnoController controller = new TurnoController(service);

        TurnoRequestDTO dto = new TurnoRequestDTO(1L, 1L, LocalDateTime.now().plusDays(1), "Pendiente");
        TurnoResponseDTO responseDTO = new TurnoResponseDTO(1L, LocalDateTime.now().plusDays(1), "Pendiente", "Dante", "Juan");

        when(service.crearTurno(dto)).thenReturn(responseDTO);

        var response = controller.crearTurno(dto);

        assertEquals("Pendiente", response.getEstado());
        assertNotNull(response.getId());
    }
}