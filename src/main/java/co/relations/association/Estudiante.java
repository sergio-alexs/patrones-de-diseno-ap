package co.relations.association;

/**
 * Representa la otra clase en la relación de Asociación.
 * En esta asociación unidireccional, el Estudiante no conoce al Profesor,
 * pero el Profesor sí conoce al Estudiante.
 */
 // Clase pública Estudiante
public class Estudiante {

    // Atributo privado de tipo String para almacenar el nombre del estudiante
    private String nombre;

    // Constructor público que inicializa el nombre del estudiante
    public Estudiante(String nombre) {
        this.nombre = nombre;
    }

    // Método getter público para obtener el nombre
    public String getNombre() {
        return nombre;
    }

    // Método setter público para cambiar el nombre
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
