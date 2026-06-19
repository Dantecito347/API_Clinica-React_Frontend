package com.programacionIV.api_clinica_backend.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import java.util.List;

@Entity
public class Medico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String apellido;
    private String matricula;
    @ManyToMany
    private List<Especialidad> especialidades;
    @OneToMany(mappedBy = "medico")
    private List<Turno> turnos;

    public Medico() {}
    
    public Medico(String nombre, String apellido, String matricula) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.matricula = matricula;
    }

    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}
    public String getNombre() {return nombre;}
    public void setNombre(String nombre) {this.nombre = nombre;}
    public String getApellido() {return apellido;}
    public void setApellido(String apellido) {this.apellido = apellido;}
    public String getMatricula() {return matricula;}
    public void setMatricula(String matricula) {this.matricula = matricula;}
    public List<Especialidad> getEspecialidades() {return especialidades;}
    public void setEspecialidades(List<Especialidad> especialidades) {this.especialidades = especialidades;}
    public List<Turno> getTurnos() {return turnos;}
    public void setTurnos(List<Turno> turnos) {this.turnos = turnos;}
}
