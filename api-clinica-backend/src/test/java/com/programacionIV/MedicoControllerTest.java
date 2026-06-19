package com.programacionIV.api_clinica_backend;
import com.programacionIV.api_clinica_backend.controller.MedicoController;
import com.programacionIV.api_clinica_backend.dto.MedicoRequestDTO;
import com.programacionIV.api_clinica_backend.dto.MedicoResponseDTO;
import com.programacionIV.api_clinica_backend.service.MedicoService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class MedicoControllerTest {
    @Test
    void crearMedico_deberiaRetornarMedico() {
        MedicoService service = mock(MedicoService.class);
        MedicoController controller = new MedicoController(service);

        MedicoRequestDTO dto = new MedicoRequestDTO("Juan", "Perez", "MAT123");
        MedicoResponseDTO responseDTO = new MedicoResponseDTO(1L, "Juan", "Perez", "MAT123");
        when(service.crearMedico(dto)).thenReturn(responseDTO);

        var response = controller.crearMedico(dto);

        assertEquals("Juan", response.getNombre());
        assertNotNull(response.getId());
    }
}