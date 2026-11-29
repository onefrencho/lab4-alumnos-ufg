package edu.ufg.alumnos.ordenamiento;

import java.text.Collator;
import java.util.Comparator;
import java.util.Locale;

import edu.ufg.alumnos.modelo.Alumno;

/**
 * Criterios para comparar alumnos. Cada metodo devuelve un Comparator
 * que luego se le pasa al Selection Sort.
 */
public final class ComparadoresAlumno {

    private ComparadoresAlumno() {
        // Solo tiene metodos estaticos.
    }

    /** Carnet de menor a mayor. */
    public static Comparator<Alumno> porCarnet() {
        return Comparator.comparing(Alumno::getCarnet);
    }

    /** Orden alfabetico en español por apellido y, en caso de empate, por nombre. */
    public static Comparator<Alumno> porApellido() {
        Collator alfabeto = Collator.getInstance(Locale.forLanguageTag("es"));
        // Ignora mayusculas y tildes y conserva la ñ como letra distinta.
        alfabeto.setStrength(Collator.PRIMARY);
        return Comparator.comparing(Alumno::getApellido, alfabeto)
                .thenComparing(Alumno::getNombre, alfabeto);
    }

    /** Promedio de mayor a menor. */
    public static Comparator<Alumno> porPromedioDesc() {
        return Comparator.comparingDouble(Alumno::getPromedio).reversed();
    }
}
