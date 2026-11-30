package edu.ufg.alumnos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import edu.ufg.alumnos.modelo.Alumno;
import edu.ufg.alumnos.ordenamiento.ComparadoresAlumno;
import edu.ufg.alumnos.ordenamiento.Ordenamiento;

class OrdenamientoTest {

    // Lista pequeña desordenada para probar los tres criterios
    private ArrayList<Alumno> lista() {
        ArrayList<Alumno> l = new ArrayList<>();
        l.add(new Alumno("MR230145", "Mariela", "Rivas", 20, "Sistemas", 8.45, 2023));
        l.add(new Alumno("AH240312", "Andrea", "Hernandez", 19, "Arquitectura", 9.20, 2024));
        l.add(new Alumno("JP220087", "Jose", "Portillo", 22, "Industrial", 7.10, 2022));
        l.add(new Alumno("CL210056", "Carlos", "Lopez", 23, "Sistemas", 6.85, 2021));
        return l;
    }

    @Test
    void ordenaPorCarnet() {
        ArrayList<Alumno> l = lista();
        Ordenamiento.seleccion(l, ComparadoresAlumno.porCarnet());
        assertEquals("AH240312", l.get(0).getCarnet());
        assertEquals("CL210056", l.get(1).getCarnet());
        assertEquals("JP220087", l.get(2).getCarnet());
        assertEquals("MR230145", l.get(3).getCarnet());
    }

    @Test
    void ordenaPorApellido() {
        ArrayList<Alumno> l = lista();
        Ordenamiento.seleccion(l, ComparadoresAlumno.porApellido());
        assertEquals("Hernandez", l.get(0).getApellido());
        assertEquals("Lopez", l.get(1).getApellido());
        assertEquals("Portillo", l.get(2).getApellido());
        assertEquals("Rivas", l.get(3).getApellido());
    }

    @Test
    void ordenaPorPromedioDeMayorAMenor() {
        ArrayList<Alumno> l = lista();
        Ordenamiento.seleccion(l, ComparadoresAlumno.porPromedioDesc());
        assertEquals(9.20, l.get(0).getPromedio());
        assertEquals(8.45, l.get(1).getPromedio());
        assertEquals(7.10, l.get(2).getPromedio());
        assertEquals(6.85, l.get(3).getPromedio());
    }

    @Test
    void listaVaciaNoFalla() {
        ArrayList<Alumno> vacia = new ArrayList<>();
        Ordenamiento.seleccion(vacia, ComparadoresAlumno.porCarnet());
        assertEquals(0, vacia.size());
    }

    @Test
    void listaDeUnSoloAlumno() {
        ArrayList<Alumno> l = new ArrayList<>();
        l.add(new Alumno("MR230145", "Mariela", "Rivas", 20, "Sistemas", 8.45, 2023));
        Ordenamiento.seleccion(l, ComparadoresAlumno.porPromedioDesc());
        assertEquals(1, l.size());
        assertEquals("MR230145", l.get(0).getCarnet());
    }

    @Test
    void promediosRepetidosQuedanJuntos() {
        ArrayList<Alumno> l = lista();
        l.add(new Alumno("GC210099", "Gabriela", "Castillo", 22, "Diseno", 9.20, 2021));
        Ordenamiento.seleccion(l, ComparadoresAlumno.porPromedioDesc());
        assertEquals(9.20, l.get(0).getPromedio());
        assertEquals(9.20, l.get(1).getPromedio());
        assertEquals(6.85, l.get(4).getPromedio());
    }

    @Test
    void listaOCriterioNuloLanzaExcepcion() {
        assertThrows(NullPointerException.class,
                () -> Ordenamiento.seleccion(null, ComparadoresAlumno.porCarnet()));
        assertThrows(NullPointerException.class,
                () -> Ordenamiento.seleccion(lista(), null));
    }
}
