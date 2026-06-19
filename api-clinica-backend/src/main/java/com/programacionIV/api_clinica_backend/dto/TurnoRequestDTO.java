package com.programacionIV.api_clinica_backend.dto;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Future;
import java.time.LocalDateTime;
public class TurnoRequestDTO {
    @NotNull(message = "La fecha y hora no pueden ser nulas")
    @Future(message = "El turno debe ser en una fecha futura")
    private LocalDateTime fechaHora;
    @NotNull(message = "El estado no puede ser nulo")
    private String estado;
    @NotNull(message = "Debe especificar el paciente")
    private Long pacienteId;
    @NotNull(message = "Debe especificar el médico")
    private Long medicoId;

    public TurnoRequestDTO() {}

    public TurnoRequestDTO(Long pacienteId, Long medicoId, LocalDateTime fechaHora, String estado) {
        this.pacienteId = pacienteId;
        this.medicoId = medicoId;
        this.fechaHora = fechaHora;
        this.estado = estado;
    }

    public LocalDateTime getFechaHora() { return fechaHora; }
    public void setFechaHora(LocalDateTime fechaHora) { this.fechaHora = fechaHora; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public Long getPacienteId() { return pacienteId; }
    public void setPacienteId(Long pacienteId) { this.pacienteId = pacienteId; }
    public Long getMedicoId() { return medicoId; }
    public void setMedicoId(Long medicoId) { this.medicoId = medicoId; }
}
