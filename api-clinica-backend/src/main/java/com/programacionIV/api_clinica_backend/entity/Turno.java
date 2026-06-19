package com.programacionIV.api_clinica_backend.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import java.time.LocalDateTime;

@Entity
public class Turno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime fechaHora;
    private String estado;
    @ManyToOne
    private Paciente paciente;
    @ManyToOne
    private Medico medico;

    public Turno() {}

    public Turno(LocalDateTime fechaHora, String estado, Paciente paciente, Medico medico) {
        this.fechaHora = fechaHora;
        this.estado = estado;
        this.paciente = paciente;
        this.medico = medico;
    }

    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}
    public LocalDateTime getFechaHora() {return fechaHora;}
    public void setFechaHora(LocalDateTime fechaHora) {this.fechaHora = fechaHora;}
    public String getEstado() {return estado;}
    public void setEstado(String estado) {this.estado = estado;}
    public Paciente getPaciente() {return paciente;}
    public void setPaciente(Paciente paciente) {this.paciente = paciente;}
    public Medico getMedico() {return medico;}
    public void setMedico(Medico medico) {this.medico = medico;}
}
