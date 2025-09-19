package com.example.PreparcialUribe.modelos;

import com.example.PreparcialUribe.ayudas.Parentesco;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "acudientes")
public class Acudiente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Enumerated(EnumType.STRING)
    @Column(name = "parentesco", nullable = false, unique = false)
    private Parentesco parentesco;
    @Column(name = "nombres", nullable = false, unique = false, length = 50)
    private String nombres;
    @Column(name = "telefono", nullable = true, unique = true, length = 12)
    private String telefono;
    @Column(name = "direccion", nullable = true, unique = true, length = 30)
    private String direccion;

    //RELACIONANDOME CON ESTUDIANTE
    @OneToOne(mappedBy = "acudiente")
    @JsonBackReference(value = "relacionestudianteacudiente")
    private  Estudiante estudiante;


    public Acudiente() {
    }

    public Acudiente(Integer id, Parentesco parentesco, String nombres, String telefono,
                     String direccion) {
        this.id = id;
        this.parentesco = parentesco;
        this.nombres = nombres;
        this.telefono = telefono;
        this.direccion = direccion;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Parentesco getParentesco() {
        return parentesco;
    }

    public void setParentesco(Parentesco parentesco) {
        this.parentesco = parentesco;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public void setEstudiante(Estudiante estudiante) {
        this.estudiante = estudiante;
    }
}
