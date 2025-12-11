package edu.proyectos.redsocial.model;

/**
 * Clase base muy sencilla para representar una entidad con un nombre.
 * Esta clase sirve como el "padre" de otros modelos de datos.
 */
public class BaseEntity {
    private String nombre;

    /**
     * Constructor que inicializa el nombre de la entidad.
     * @param nombre El nombre o identificador de la entidad (ej. nombre de usuario).
     */
    public BaseEntity(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el nombre de la entidad.
     * @return El nombre de la entidad.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece o actualiza el nombre de la entidad.
     * @param nombre El nuevo nombre de la entidad.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}