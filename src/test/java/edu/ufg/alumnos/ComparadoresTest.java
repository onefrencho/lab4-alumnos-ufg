package edu.ufg.alumnos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import edu.ufg.alumnos.modelo.Alumno;
import edu.ufg.alumnos.ordenamiento.ComparadoresAlumno;

class ComparadoresTest {

    private final Alumno rivas = new Alumno("MR230145", "Mariela", "Rivas", 20, "Sistemas", 8.45, 2023);
    private final Alumno hernandez = new Alumno("AH240312", "Andrea", "Hernandez", 19, "Arquitectura", 9.20, 2024);

    @Test
    void carnetAscendente() {
        assertTrue(ComparadoresAlumno.porCarnet().compare(hernandez, rivas) < 0);
        assertTrue(ComparadoresAlumno.porCarnet().compare(rivas, hernandez) > 0);
    }

    @Test
    void apellidoAscendente() {
        assertTrue(ComparadoresAlumno.porApellido().compare(hernandez, rivas) < 0);
    }

    @Test
    void apellidoIgualDesempataPorNombre() {
        Alumno fernando = new Alumno("FR220129", "Fernando", "Rivas", 22, "Sistemas", 5.90, 2022);
        assertTrue(ComparadoresAlumno.porApellido().compare(fernando, rivas) < 0);
    }

    @Test
    void apellidoIgnoraMayusculasYTildes() {
        Alumno conTilde = new Alumno("VH230077", "Andrea", "Hernández", 20, "Mercadeo", 8.20, 2023);
        assertEquals(0, ComparadoresAlumno.porApellido().compare(conTilde, hernandez));
    }

    @Test
    void promedioDescendente() {
        // El de mayor promedio va primero
        assertTrue(ComparadoresAlumno.porPromedioDesc().compare(hernandez, rivas) < 0);
    }

    @Test
    void mismoPromedioDaCero() {
        Alumno otro = new Alumno("GC210099", "Gabriela", "Castillo", 22, "Diseno", 9.20, 2021);
        assertEquals(0, ComparadoresAlumno.porPromedioDesc().compare(otro, hernandez));
    }
}
