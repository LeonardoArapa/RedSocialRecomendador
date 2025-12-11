package edu.proyectos.redsocial.core;

import edu.proyectos.redsocial.model.*;
import java.util.*;
import java.util.stream.Collectors; // Necesario para algunas operaciones de PageRank

/**
 * Clase principal de coordinación del proyecto "Recomendador en red social".
 * Se encarga de orquestar las llamadas a las clases de algoritmo
 * y de ofrecer métodos sencillos que puedan ser invocados desde App.
 *
 * Algoritmos principales en este proyecto: Amigos-de-amigos y esqueleto de PageRank.
 *
 * Diagrama ASCII de colaboración:
 *
 * [App] ---> [Proyecto9Controller] ---> [AlgoritmoCore] ---> [Modelos]
 *
 * Consejos para el estudiante:
 * - Este es un buen punto de entrada para entender el flujo de alto nivel.
 * - No implementes aquí toda la lógica; delega a otras clases del paquete core.
 * - Mantén métodos pequeños y con nombres descriptivos.
 */
public class Proyecto9Controller {

    // Lista para almacenar los datos de los usuarios (entidades)
    private final List<BaseEntity> datos = new ArrayList<>();
    
    // Instancia de las clases que contienen la lógica
    private final AlgoritmoHelper9 helper = new AlgoritmoHelper9();
    private final VistaHelper9 vista = new VistaHelper9();

    /**
     * Carga algunos datos de ejemplo en memoria.
     * Define los usuarios y sus amistades (el grafo social).
     */
    public void demoCargarDatos() {
        // Limpiar y cargar datos base (DetailEntity9 para los intereses)
        datos.clear();
        datos.add(new DetailEntity9("Ana", "Intereses: Ciencia ficción, Deporte"));
        datos.add(new DetailEntity9("Beto", "Intereses: Juegos, Historia"));
        datos.add(new DetailEntity9("Carlos", "Intereses: Deporte, Música pop"));
        datos.add(new DetailEntity9("Diana", "Intereses: Ciencia ficción, Cocina"));
        datos.add(new DetailEntity9("Elena", "Intereses: Arte, Música clásica"));
        datos.add(new DetailEntity9("Fer", "Intereses: Tecnología, Cine"));

        // Limpiar y cargar grafo social (relaciones de amistad)
        helper.limpiarGrafo();
        helper.agregarAmistad("Ana", "Beto");
        helper.agregarAmistad("Ana", "Carlos");
        helper.agregarAmistad("Ana", "Diana");
        helper.agregarAmistad("Ana", "Elena");

        helper.agregarAmistad("Beto", "Carlos");
        helper.agregarAmistad("Beto", "Elena");

        helper.agregarAmistad("Carlos", "Elena");
        
        helper.agregarAmistad("Diana", "Fer");
        helper.agregarAmistad("Diana", "Elena");

        System.out.println("----------------------------------------");
        System.out.println("Datos cargados. Nodos en el grafo: " + helper.getGrafoSize());
        System.out.println("Relaciones cargadas: Ana, Beto, Carlos, Diana, Elena, Fer.");
        System.out.println("----------------------------------------");
    }

    /**
     * Ejecuta una operación principal de demostración, usando
     * las clases de algoritmo del paquete core.
     */
    public void demoOperacionPrincipal() {
        if (helper.getGrafoSize() == 0) {
            vista.imprimirBanner("ERROR: ¡Debes cargar los datos primero!");
            System.out.println("Selecciona la opción 1 del menú.");
            return;
        }

        vista.imprimirBanner("DEMO DE ALGORITMOS");
        Scanner scanner = new Scanner(System.in);
        String op = "";

        while (!op.equals("0")) {
            System.out.println("\n--- SUBMENÚ ---");
            System.out.println("1. Recomendar Amigos (Amigos-de-Amigos)");
            System.out.println("2. Calcular Popularidad (PageRank simplificado)");
            System.out.println("0. Volver al menú principal");
            System.out.print("Elige una operación: ");
            op = scanner.nextLine().trim();

            if (op.equals("1")) {
                System.out.print("\nIngresa el nombre de usuario a recomendar: ");
                String user = scanner.nextLine().trim();
                List<Map.Entry<String, Integer>> recs = helper.recomendarAmigos(user);

                vista.imprimirBanner("SUGERENCIAS PARA " + user.toUpperCase() + " ---");
                if (recs.isEmpty()) {
                    System.out.println("No hay sugerencias o el usuario no existe.");
                } else {
                    for (Map.Entry<String, Integer> entry : recs) {
                        System.out.println("- " + entry.getKey() + " (" + entry.getValue() + " amigos en común)");
                    }
                }

            } else if (op.equals("2")) {
                System.out.println("\nCalculando popularidad (20 iteraciones)...");
                Map<String, Double> ranks = helper.calcularPageRank(20);
                
                // Ordenar para mostrar el Top
                ranks.entrySet().stream()
                    .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                    .forEach(entry -> {
                        System.out.printf("- %s: Score %.4f\n", entry.getKey(), entry.getValue());
                    });
                
                System.out.println("\nNota: 'Ana' debería tener el score más alto por tener más conexiones.");
            }
        }
    }

    /**
     * TAREA DEL ESTUDIANTE:
     * Llama a un método que implementa la búsqueda de usuarios por interés.
     */
    public void demoTareaEstudiante() {
        if (helper.getGrafoSize() == 0) {
            vista.imprimirBanner("ERROR: ¡Debes cargar los datos primero!");
            System.out.println("Selecciona la opción 1 del menú.");
            return;
        }
        
        vista.imprimirBanner("TAREA DEL ESTUDIANTE: BÚSQUEDA");
        
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingresa el término de búsqueda (ej. 'Deporte'): ");
        String termino = scanner.nextLine().trim();
        
        // La lógica está implementada en AlgoritmoHelper9
        List<String> resultados = helper.buscarUsuariosPorInteres(datos, termino);
        
        if (resultados.isEmpty()) {
            System.out.println("No se encontraron usuarios con el interés: " + termino);
        } else {
            System.out.println("\nUsuarios encontrados con el interés '" + termino + "':");
            resultados.forEach(System.out::println);
        }
        System.out.println("\n>>> Revisa el método 'buscarUsuariosPorInteres' en AlgoritmoHelper9.java. <<<");
    }

    /**
     * Cómo modificar este proyecto sin romperlo:
     * - Si quieres agregar nuevos campos a los modelos, hazlo en el paquete model.
     * - Si quieres agregar nuevas operaciones, crea nuevos métodos públicos aquí
     * y llámalos desde App a través del menú.
     * - Evita cambiar los paquetes o los nombres de las clases sin actualizar los imports.
     */
}