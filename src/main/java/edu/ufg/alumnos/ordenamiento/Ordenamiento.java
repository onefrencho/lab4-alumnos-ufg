package edu.ufg.alumnos.ordenamiento;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Objects;

import edu.ufg.alumnos.modelo.Alumno;

/**
 * Algoritmo de ordenamiento por seleccion hecho a mano.
 * No se debe usar Collections.sort ni List.sort.
 */
public final class Ordenamiento {

    private Ordenamiento() {
    }

    /**
     * Ordena la lista que recibe usando Selection Sort y el criterio indicado.
     *
     * @param alumnos  lista a ordenar (se modifica la misma lista)
     * @param criterio Comparator que decide el orden
     * @throws NullPointerException si la lista o el criterio es nulo
     */
    public static void seleccion(ArrayList<Alumno> alumnos, Comparator<Alumno> criterio) {
        Objects.requireNonNull(alumnos, "La lista de alumnos no puede ser nula");
        Objects.requireNonNull(criterio, "El criterio no puede ser nulo");

        for (int i = 0; i < alumnos.size() - 1; i++) {
            int menor = i;
            for (int j = i + 1; j < alumnos.size(); j++) {
                if (criterio.compare(alumnos.get(j), alumnos.get(menor)) < 0) {
                    menor = j;
                }
            }

            if (menor != i) {
                Alumno actual = alumnos.get(i);
                alumnos.set(i, alumnos.get(menor));
                alumnos.set(menor, actual);
            }
        }
    }
}
