package com.hector.sistemaescolar.repository;

import com.hector.sistemaescolar.entity.AlumnoMateria;
import com.hector.sistemaescolar.entity.AlumnoMateriaId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlumnoMateriaRepository
        extends JpaRepository<AlumnoMateria, AlumnoMateriaId> {
}