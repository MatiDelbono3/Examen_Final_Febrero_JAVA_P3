package org.example.Entities;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "Inscripcion")
public class Inscripcion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idInscripcion;

    @ManyToOne
    @JoinColumn(name = "idAlumno", nullable = false)
    private Alumno alumno ;

    private LocalDateTime fechaInscripcion;
    private String materia;
    private String estado;
    private int notaFinal;

    public Inscripcion(Alumno alumno, LocalDate fechaInscripcion,String materia, String estado, int notaFinal) {
        this.alumno=alumno;
        this.fechaInscripcion= fechaInscripcion.atStartOfDay();
        this.materia=materia;
        this.estado=estado;
        this.notaFinal=notaFinal;

    }

    public int getIdInscripcion() {
        return idInscripcion;
    }

    public void setIdInscripcion(int idInscripcion) {
        this.idInscripcion = idInscripcion;
    }

    public Alumno getAlumno() {
        return alumno;
    }

    public void setAlumno(Alumno alumno) {
        this.alumno = alumno;
    }

    public LocalDateTime getFechaInscripcion() {
        return fechaInscripcion;
    }

    public void setFechaInscripcion(LocalDateTime fechaInscripcion) {
        this.fechaInscripcion = fechaInscripcion;
    }

    public String getMateria() {
        return materia;
    }

    public void setMateria(String materia) {
        this.materia = materia;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getNotaFinal() {
        return notaFinal;
    }

    public void setNotaFinal(int notaFinal) {
        this.notaFinal = notaFinal;
    }
    public Inscripcion(Alumno alumno, LocalDateTime fechaInscripcion, String estado, String materia, int notaFinal) {
        this.alumno = alumno;
        this.fechaInscripcion = fechaInscripcion;
        this.materia = materia;
        this.estado = estado;
    }
}


