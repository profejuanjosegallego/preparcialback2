package com.example.PreparcialUribe.modelos;

import com.example.PreparcialUribe.ayudas.EstadoEstudiante;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name="estudiantes")
public class Estudiante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "nombres", nullable = false, unique = false, length = 50)
    private String nombres;
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false, unique = false)
    private EstadoEstudiante estado;
    @Column(name = "semestre", nullable = false, unique = false)
    private Integer semestre;
    @Column(name = "carrera", nullable = false, unique = false, length = 50)
    private String carrera;
    @Column(name = "fechaNacimiento", nullable = false, unique = false)
    private LocalDate fechaNacimiento;

    //RELACIONANDOME CON ACUDIENTE
    @OneToOne
    @JoinColumn(name = "fk_acudiente", referencedColumnName = "id")
    @JsonManagedReference(value = "relacionestudianteacudiente")
    private Acudiente acudiente;

    //RELACIONANDOME CON ASISTENCIA
    @OneToMany(mappedBy = "estudiante")
    @JsonManagedReference(value = "relacionestudianteasistencia")
    private List<Asistencia> asistencias;

    public Estudiante() {
    }

    public Estudiante(Integer id, String nombres, EstadoEstudiante estado, Integer semestre,
                      String carrera, LocalDate fechaNacimiento) {
        this.id = id;
        this.nombres = nombres;
        this.estado = estado;
        this.semestre = semestre;
        this.carrera = carrera;
        this.fechaNacimiento = fechaNacimiento;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public EstadoEstudiante getEstado() {
        return estado;
    }

    public void setEstado(EstadoEstudiante estado) {
        this.estado = estado;
    }

    public Integer getSemestre() {
        return semestre;
    }

    public void setSemestre(Integer semestre) {
        this.semestre = semestre;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public Acudiente getAcudiente() {
        return acudiente;
    }

    public void setAcudiente(Acudiente acudiente) {
        this.acudiente = acudiente;
    }

    public List<Asistencia> getAsistencias() {
        return asistencias;
    }

    public void setAsistencias(List<Asistencia> asistencias) {
        this.asistencias = asistencias;
    }
}
