package edu.ufg.alumnos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import edu.ufg.alumnos.datos.ExcelReader;
import edu.ufg.alumnos.modelo.Alumno;

class ExcelReaderTest {

    @Test
    void leeValidosYOmiteInvalidos() throws IOException {
        ExcelReader lector = new ExcelReader();
        ArrayList<Alumno> lista = lector.leer("datos/alumnos.xlsx");

        assertEquals(21, lista.size());
        assertEquals(4, lector.getFilasOmitidas());
        assertEquals("MR230145", lista.get(0).getCarnet());
    }

    @Test
    void todosLosAlumnosLeidosSonValidos() throws IOException {
        ArrayList<Alumno> lista = new ExcelReader().leer("datos/alumnos.xlsx");

        for (Alumno a : lista) {
            assertFalse(a.getCarnet().isEmpty());
            assertFalse(a.getCarrera().isEmpty());
            assertTrue(a.getPromedio() >= 0 && a.getPromedio() <= 10);
        }
    }

    @Test
    void archivoInexistenteLanzaIOException() {
        assertThrows(IOException.class,
                () -> new ExcelReader().leer("no-existe.xlsx"));
    }
}