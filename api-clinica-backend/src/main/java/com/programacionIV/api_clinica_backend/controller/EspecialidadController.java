package com.programacionIV.api_clinica_backend.controller;
import com.programacionIV.api_clinica_backend.dto.EspecialidadRequestDTO;
import com.programacionIV.api_clinica_backend.dto.EspecialidadResponseDTO;
import com.programacionIV.api_clinica_backend.service.EspecialidadService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;



@RestController
@RequestMapping("/especialidades")
public class EspecialidadController {
    private final EspecialidadService especialidadService;

    public EspecialidadController(EspecialidadService especialidadService){
        this.especialidadService = especialidadService;
    }

    @PostMapping
    public EspecialidadResponseDTO crearEspecialidad(@RequestBody EspecialidadRequestDTO dto){
        return especialidadService.crearEspecialidad(dto);
    }

    @GetMapping
    public List <EspecialidadResponseDTO> listarEspecialidades(){
        return especialidadService.listarEspecialidades();
    }
    
    @GetMapping("/buscar")
    public EspecialidadResponseDTO buscarPorNombre(@RequestParam String nombre){
        return especialidadService.buscarPorNombre(nombre);
    }
    
    @PutMapping("/{id}")
   public EspecialidadResponseDTO actualizarEspecialidad(@PathVariable Long id, @RequestBody EspecialidadRequestDTO dto){
        return especialidadService.actualizarEspecialidad(id, dto);
    }

    @DeleteMapping("/{id}")
    public String eliminarEspecialidad(@PathVariable Long id){
        especialidadService.eliminarEspecialidad(id);
        return "Especialidad eliminada con exito.";
    } 
}
