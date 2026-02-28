package com.hector.sistemaescolar.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "alumno_materia")
public class AlumnoMateria {

    @EmbeddedId
    private AlumnoMateriaId id;

    @ManyToOne
    @MapsId("idAlumno")
    @JoinColumn(name = "id_alumno")
    private Alumno alumno;

    @ManyToOne
    @MapsId("idMateria")
    @JoinColumn(name = "id_materia")
    private Materia materia;

    public AlumnoMateria() {}

    public AlumnoMateria(Alumno alumno, Materia materia) {
        this.alumno = alumno;
        this.materia = materia;
        this.id = new AlumnoMateriaId(alumno.getId(), materia.getId());
    }

    public AlumnoMateriaId getId() {
        return id;
    }

    public void setId(AlumnoMateriaId id) {
        this.id = id;
    }

    public Alumno getAlumno() {
        return alumno;
    }

    public void setAlumno(Alumno alumno) {
        this.alumno = alumno;
    }

    public Materia getMateria() {
        return materia;
    }

    public void setMateria(Materia materia) {
        this.materia = materia;
    }
}