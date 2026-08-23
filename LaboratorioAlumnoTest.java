package com.mycompany.practicak;



import com.mycompany.practicak.Alumno;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class LaboratorioAlumnoTest {

    private Alumno[] alumnosDesordenados;
    private Alumno[] esperadosPorCodigo;
    private Alumno[] esperadosPorNombre;

    @BeforeEach
    public void setUp() {
        alumnosDesordenados = new Alumno[]{
            new Alumno("U202103", "Carlos"),
            new Alumno("U202101", "Ana"),
            new Alumno("U202102", "Beatriz")
        };

        esperadosPorCodigo = new Alumno[]{
            new Alumno("U202101", "Ana"),
            new Alumno("U202102", "Beatriz"),
            new Alumno("U202103", "Carlos")
        };

        esperadosPorNombre = new Alumno[]{
            new Alumno("U202101", "Ana"),
            new Alumno("U202102", "Beatriz"),
            new Alumno("U202103", "Carlos")
        };
    }

    @Test
    public void testOrdenamientoBurbujaPorCodigo() {
        Alumno[] copia = alumnosDesordenados.clone();
        OrdenamientoAlumno.burbujaPorCodigo(copia);
        assertArrayEquals(esperadosPorCodigo, copia);
    }

    @Test
    public void testOrdenamientoSeleccionPorNombre() {
        Alumno[] copia = alumnosDesordenados.clone();
        OrdenamientoAlumno.seleccionPorNombre(copia);
        assertArrayEquals(esperadosPorNombre, copia);
    }

    @Test
    public void testOrdenamientoInsercionPorCodigo() {
        Alumno[] copia = alumnosDesordenados.clone();
        OrdenamientoAlumno.insercionPorCodigo(copia);
        assertArrayEquals(esperadosPorCodigo, copia);
    }
}