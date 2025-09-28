package es.etx.mvc.controller;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import es.etx.mvc.model.Alumno;

@ExtendWith(MockitoExtension.class)
public class AlumnosControllerTest {
    
    @InjectMocks
    AlumnosController controller;

    @Mock
    es.etx.mvc.model.bd.AlumnosDAOImp dao;

    @Test
    public void insertAlumnoTest() throws Exception{

        Mockito.when(dao.insert(any())).thenReturn(1);

        assertAll( "Inserccion",
            () -> assertEquals(1, controller.insertAlumno("Maria", "Algo", "18")),
            () -> assertEquals(1, controller.insertAlumno("Pablo", "Numero1", "20")),
            () -> assertEquals(1, controller.insertAlumno("Numero2", "Numero", "9")),
            () -> assertEquals(1, controller.insertAlumno("Manuel", "Garcia", "0")),
            () -> assertEquals(1, controller.insertAlumno("Manuel", "Garcia", "-1"))
        );

        assertEquals(-1, controller.insertAlumno("Maria", "Algo", "letra"), "Si la edad no es un entero regresa -1");
    }

    @Test
    public void getAllAlumnosTest() throws Exception{

        final int NOMBRE_NUM = 0;
        final int APELLIDO_NUM = 1;
        final int EDAD_NUM = 2;

        List<Alumno> alumnos = new ArrayList<>();

        alumnos.add(new Alumno("Nombre1", "Apellido1", 20));
        alumnos.add(new Alumno("Nombre2", "Apellido2", 21));
        alumnos.add(new Alumno("Nombre3", "Apellido3", 22));

        Mockito.when(dao.getAll()).thenReturn(alumnos);

        List<List<String>> listaAlumnos = controller.getAllAlumnos();

        assertAll(
          () -> assertEquals("Nombre1", listaAlumnos.get(0).get(NOMBRE_NUM), "0: Alumno1 - Nombre"),
          () -> assertEquals("Apellido2", listaAlumnos.get(1).get(APELLIDO_NUM), "1: Alumno2 - Apellido"),
          () -> assertEquals("22", listaAlumnos.get(2).get(EDAD_NUM), "1: Alumno3 - edad"),
          () -> assertEquals("Nombre3", listaAlumnos.get(2).get(NOMBRE_NUM), "1: Alumno3 - nombre")

        );

    }
}
