package edu.proyectos.redsocial.core;

/**
 * Clase auxiliar muy simple cuyo objetivo principal es
 * servir de ejemplo de cómo dividir la lógica en varias clases.
 * Contiene métodos de utilidad para el formato de la consola.
 */
public class VistaHelper9 {

    /**
     * Imprime un título rodeado de guiones para resaltarlo en la consola.
     * @param titulo El texto que se mostrará como banner.
     */
    public void imprimirBanner(String titulo) {
        System.out.println("----------------------------------------");
        System.out.println(" " + titulo);
        System.out.println("----------------------------------------");
    }
}