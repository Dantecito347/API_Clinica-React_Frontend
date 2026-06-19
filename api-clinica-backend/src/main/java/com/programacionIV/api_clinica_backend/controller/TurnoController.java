package com.programacionIV.api_clinica_backend.controller;
import com.programacionIV.api_clinica_backend.dto.TurnoRequestDTO;
import com.programacionIV.api_clinica_backend.dto.TurnoResponseDTO;
import com.programacionIV.api_clinica_backend.service.TurnoService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/turnos")
public class TurnoController {
    private final TurnoService turnoService;

    public TurnoController(TurnoService turnoService) {
        this.turnoService = turnoService;
    }

    @PostMapping
    public TurnoResponseDTO crearTurno(@RequestBody TurnoRequestDTO dto) {
        return turnoService.crearTurno(dto);
    }

    @GetMapping
    public List<TurnoResponseDTO> listarTurnos() {
        return turnoService.listarTurnos();
    }

    @GetMapping("/medico/{id}/confirmados")
    public List<TurnoResponseDTO> turnosConfirmadosPorMedico(@PathVariable Long id) {
        return turnoService.turnosConfirmadosPorMedico(id);
    }

    @PutMapping("/{id}")
    public TurnoResponseDTO actualizarTurno(@PathVariable Long id, @RequestBody TurnoRequestDTO dto) {
        return turnoService.actualizarTurno(id, dto);
    }

    @DeleteMapping("/{id}")
    public String cancelarTurno(@PathVariable Long id) {
        turnoService.cancelarTurno(id);
        return "Turno cancelado con éxito";
    }
}
