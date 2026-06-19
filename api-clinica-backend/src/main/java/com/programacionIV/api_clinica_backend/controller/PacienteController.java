package com.programacionIV.api_clinica_backend.controller;
import com.programacionIV.api_clinica_backend.dto.PacienteRequestDTO;
import com.programacionIV.api_clinica_backend.dto.PacienteResponseDTO;
import com.programacionIV.api_clinica_backend.service.PacienteService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {
    private final PacienteService pacienteService;

    public PacienteController(PacienteService pacienteService) {
        this.pacienteService = pacienteService;
    }

    @PostMapping
    public PacienteResponseDTO crearPaciente(@RequestBody PacienteRequestDTO dto) {
        return pacienteService.crearPaciente(dto);
    }

    @GetMapping
    public List<PacienteResponseDTO> listarPacientes() {
        return pacienteService.listarPacientes();
    }

    @GetMapping("/buscar")
    public PacienteResponseDTO buscarPorDni(@RequestParam String dni) {
        return pacienteService.buscarPorDni(dni);
    }

    @PutMapping("/{id}")
    public PacienteResponseDTO actualizarPaciente(@PathVariable Long id, @RequestBody PacienteRequestDTO dto) {
        return pacienteService.actualizarPaciente(id, dto);
    }

    @DeleteMapping("/{id}")
    public String eliminarPaciente(@PathVariable Long id) {
        pacienteService.eliminarPaciente(id);
        return "Paciente eliminado con éxito";
    }
}
