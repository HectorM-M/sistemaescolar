INSERT INTO profesor(nombre) VALUES ('Carlos Lopez');
INSERT INTO profesor(nombre) VALUES ('Ana Martinez');
INSERT INTO profesor(nombre) VALUES ('Luis Gomez');
INSERT INTO profesor(nombre) VALUES ('Sofia Reyes');
INSERT INTO profesor(nombre) VALUES ('Mario Torres');

INSERT INTO alumno(nombre, apellido) VALUES ('Juan', 'Perez');
INSERT INTO alumno(nombre, apellido) VALUES ('Maria', 'Lopez');
INSERT INTO alumno(nombre, apellido) VALUES ('Pedro', 'Ramirez');
INSERT INTO alumno(nombre, apellido) VALUES ('Laura', 'Hernandez');
INSERT INTO alumno(nombre, apellido) VALUES ('Andres', 'Castro');

INSERT INTO materia(nombre, id_profesor) VALUES ('Matematicas', 1);
INSERT INTO materia(nombre, id_profesor) VALUES ('Historia', 2);
INSERT INTO materia(nombre, id_profesor) VALUES ('Fisica', 3);
INSERT INTO materia(nombre, id_profesor) VALUES ('Quimica', 4);
INSERT INTO materia(nombre, id_profesor) VALUES ('Ingles', 5);

INSERT INTO alumno_materia VALUES (1,1);
INSERT INTO alumno_materia VALUES (2,2);
INSERT INTO alumno_materia VALUES (3,3);
INSERT INTO alumno_materia VALUES (4,4);
INSERT INTO alumno_materia VALUES (5,5);