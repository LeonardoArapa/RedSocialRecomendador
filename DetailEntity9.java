package edu.proyectos.redsocial.model;

/**
 * Modelo de datos más específico para el proyecto "Recomendador en red social".
 * Extiende de BaseEntity para heredar la propiedad 'nombre'.
 * Puedes ampliar esta clase con más campos según lo necesites.
 */
public class DetailEntity9 extends BaseEntity {

    // Campo adicional que extiende la funcionalidad de BaseEntity
    private String descripcion;

    /**
     * Constructor que llama al constructor de la clase padre (BaseEntity)
     * y luego inicializa la descripción.
     * @param nombre El nombre del usuario/entidad.
     * @param descripcion Una cadena de texto que contiene intereses o detalles.
     */
    public DetailEntity9(String nombre, String descripcion) {
        super(nombre); // Llama a BaseEntity(nombre)
        this.descripcion = descripcion;
    }

    /**
     * Obtiene la descripción (intereses) de la entidad.
     * @return La cadena de descripción.
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Establece o actualiza la descripción de la entidad.
     * @param descripcion La nueva cadena de descripción.
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}