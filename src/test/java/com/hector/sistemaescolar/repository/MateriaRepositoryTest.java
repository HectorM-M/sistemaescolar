package com.hector.sistemaescolar.repository;

import com.hector.sistemaescolar.entity.Materia;
import com.hector.sistemaescolar.entity.Profesor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Commit;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@Transactional
@Commit
class MateriaRepositoryTest {

    @Autowired
    private MateriaRepository materiaRepository;

    @Autowired
    private ProfesorRepository profesorRepository;

    @Test
    void insertarMaterias() {

        Profesor profesor = profesorRepository.findById(1L).orElse(null);

        Materia m1 = new Materia();
        m1.setNombre("Materia Test 1");
        m1.setProfesor(profesor);

        Materia m2 = new Materia();
        m2.setNombre("Materia Test 2");
        m2.setProfesor(profesor);

        materiaRepository.save(m1);
        materiaRepository.save(m2);

        System.out.println("Materias insertadas correctamente");
    }
}