package com.example.PreparcialUribe.modelos;

import com.example.PreparcialUribe.ayudas.EstadoAsistencia;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "asistencias")
public class Asistencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "fecha", nullable = false, unique = false)
    private LocalDate fecha;
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false, unique = false)
    private EstadoAsistencia estadoAsistencia;
    @Column(name = "observacion", nullable = false, unique = false, length = 150)
    private String observacion;

    //RELACIONANDOME CON ESTUDIANTE
    @ManyToOne
    @JoinColumn(name = "fk_estudainte", referencedColumnName = "id")
    @JsonBackReference(value = "relacionestudianteasistencia")
    private Estudiante estudiante;

    public Asistencia() {
    }

    public Asistencia(Integer id, LocalDate fecha, EstadoAsistencia estadoAsistencia,
                      String observacion) {
        this.id = id;
        this.fecha = fecha;
        this.estadoAsistencia = estadoAsistencia;
        this.observacion = observacion;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public EstadoAsistencia getEstadoAsistencia() {
        return estadoAsistencia;
    }

    public void setEstadoAsistencia(EstadoAsistencia estadoAsistencia) {
        this.estadoAsistencia = estadoAsistencia;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public void setEstudiante(Estudiante estudiante) {
        this.estudiante = estudiante;
    }
}
