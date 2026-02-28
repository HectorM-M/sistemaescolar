package com.hector.sistemaescolar.repository;

import com.hector.sistemaescolar.entity.Alumno;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Commit;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@Transactional
@Commit
class AlumnoRepositoryTest {

    @Autowired
    private AlumnoRepository alumnoRepository;

    @Test
    void insertarAlumnos() {

        Alumno a1 = new Alumno();
        a1.setNombre("Alumno");
        a1.setApellido("Test1");

        Alumno a2 = new Alumno();
        a2.setNombre("Alumno");
        a2.setApellido("Test2");

        alumnoRepository.save(a1);
        alumnoRepository.save(a2);

        System.out.println("Alumnos insertados correctamente");
    }
}