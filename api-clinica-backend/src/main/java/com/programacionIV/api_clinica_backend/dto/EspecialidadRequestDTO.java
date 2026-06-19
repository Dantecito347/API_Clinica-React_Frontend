package com.programacionIV.api_clinica_backend.dto;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class EspecialidadRequestDTO {
    @NotNull(message = "El nombre de la especialidad no puede ser nulo")
    @Size(min = 3, max = 50, message = "El nombre debe tener entre 3 y 50 caracteres")
    private String nombre;

    public EspecialidadRequestDTO() {}

    public EspecialidadRequestDTO(String nombre) {
        this.nombre = nombre;
    }
    public String getNombre() {return nombre;}
    public void setNombre(String nombre) {this.nombre = nombre;}
}
