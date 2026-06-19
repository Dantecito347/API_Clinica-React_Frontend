package com.programacionIV.api_clinica_backend.controller;
import com.programacionIV.api_clinica_backend.dto.MedicoRequestDTO;
import com.programacionIV.api_clinica_backend.dto.MedicoResponseDTO;
import com.programacionIV.api_clinica_backend.service.MedicoService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/medicos")
public class MedicoController {
    private final MedicoService medicoService;

    public MedicoController(MedicoService medicoService) {
        this.medicoService = medicoService;
    }

    @PostMapping
    public MedicoResponseDTO crearMedico(@RequestBody MedicoRequestDTO dto) {
        return medicoService.crearMedico(dto);
    }

    @GetMapping
    public List<MedicoResponseDTO> listarMedicos() {
        return medicoService.listarMedicos();
    }

    @GetMapping("/buscar")
    public MedicoResponseDTO buscarPorMatricula(@RequestParam String matricula) {
        return medicoService.buscarPorMatricula(matricula);
    }

    @PutMapping("/{id}")
    public MedicoResponseDTO actualizarMedico(@PathVariable Long id, @RequestBody MedicoRequestDTO dto) {
        return medicoService.actualizarMedico(id, dto);
    }

    @DeleteMapping("/{id}")
    public String eliminarMedico(@PathVariable Long id) {
        medicoService.eliminarMedico(id);
        return "Médico eliminado con éxito";
    }
}
