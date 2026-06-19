package com.programacionIV.api_clinica_backend.dto;
public class MedicoResponseDTO{
    private Long id;
    private String nombre;
    private String apellido;
    private String matricula;

    public MedicoResponseDTO(Long id, String nombre, String apellido, String matricula) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.matricula = matricula;
    }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getMatricula() { return matricula; } 
}