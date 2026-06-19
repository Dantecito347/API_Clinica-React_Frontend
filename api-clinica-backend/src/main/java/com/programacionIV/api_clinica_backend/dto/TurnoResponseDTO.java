package com.programacionIV.api_clinica_backend.dto;
import java.time.LocalDateTime;

public class TurnoResponseDTO {
    private Long id;
    private LocalDateTime fechaHora;
    private String estado;
    private String pacienteNombre;
    private String medicoNombre;

    public TurnoResponseDTO(Long id, LocalDateTime fechaHora, String estado, String pacienteNombre, String medicoNombre) {
        this.id = id;
        this.fechaHora = fechaHora;
        this.estado = estado;
        this.pacienteNombre = pacienteNombre;
        this.medicoNombre = medicoNombre;
    }
    public Long getId() { return id; }
    public LocalDateTime getFechaHora() { return fechaHora; }
    public String getEstado() { return estado; }
    public String getPacienteNombre() { return pacienteNombre; }
    public String getMedicoNombre() { return medicoNombre; }
}
