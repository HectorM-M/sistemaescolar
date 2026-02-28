package com.hector.sistemaescolar.repository;

import com.hector.sistemaescolar.entity.Profesor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Commit;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@Transactional
@Commit
class ProfesorRepositoryTest {

    @Autowired
    private ProfesorRepository profesorRepository;

    @Test
    void insertarProfesores() {

        Profesor p1 = new Profesor();
        p1.setNombre("Profesor Test 1");

        Profesor p2 = new Profesor();
        p2.setNombre("Profesor Test 2");

        profesorRepository.save(p1);
        profesorRepository.save(p2);

        System.out.println("Profesores insertados correctamente");
    }
}
