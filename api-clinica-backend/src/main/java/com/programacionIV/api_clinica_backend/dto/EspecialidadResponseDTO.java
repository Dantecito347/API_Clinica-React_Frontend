package com.programacionIV.api_clinica_backend.dto;

public class EspecialidadResponseDTO {
    private Long id;
    private String nombre;

    public EspecialidadResponseDTO(Long id, String nombre){
        this.id = id;
        this.nombre = nombre;
    }
    public Long getId() {return id;}
    public String getNombre() {return nombre;}
}