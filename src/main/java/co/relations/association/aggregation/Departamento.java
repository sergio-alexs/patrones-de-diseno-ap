package co.relations.association.aggregation;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa la clase "Agregadora" en una relación de Agregación.
 * La Agregación es un tipo especial de Asociación que representa una relación
 * "parte-todo" más fuerte que una asociación simple, pero donde el ciclo de
 * vida de las "partes" (los Profesores) es independiente del "todo" (el Departamento).
 * Si el Departamento desaparece, los Profesores pueden seguir existiendo.
 */
public class Departamento {

    /**
     * Relación de Agregación: Un Departamento "tiene un" o "contiene" Profesores.
     * Los Profesores pueden existir independientemente del Departamento.
     */
    List<Profesor> profesores = new ArrayList<>();

    /**
     * Agrega un profesor a este departamento.
     * @param p El profesor a agregar.
     */
   public void agregarProfesor(Profesor p) {
        profesores.add(p);
    }

    /**
     * Elimina un profesor de este departamento.
     * @param p El profesor a eliminar.
     */
    public void eliminarProfesor(Profesor p) {
        profesores.remove(p);
    }

    /**
     * Lista los nombres de todos los profesores en el departamento.
     */
    public void listarProfesores() {
        System.out.println("Profesores en el departamento:");
        for (Profesor p : profesores) {
            System.out.println("- " + p.getNombre());
        }
    }

    /**
     * Hace que todos los profesores del departamento realicen su acción de enseñar.
     */
    public void ensenar() {
        for (Profesor p : profesores) {
            p.ensenar();
        }
    }
}
