package com.programacionIV.api_clinica_backend.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.ManyToMany;
import java.util.List;

@Entity
public class Especialidad {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    @ManyToMany(mappedBy = "especialidades")
    private List<Medico> medicos;

    public Especialidad() {}

    public Especialidad(String nombre) {
        this.nombre = nombre;
    }
    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}
    public String getNombre() {return nombre;}
    public void setNombre(String nombre) {this.nombre = nombre;}
    public List<Medico> getMedicos() {return medicos;}
    public void setMedicos(List<Medico> medicos) {this.medicos = medicos;}

}
