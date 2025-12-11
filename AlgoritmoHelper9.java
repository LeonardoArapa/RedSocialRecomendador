package edu.proyectos.redsocial.core;

/**
 * Clase de apoyo para operaciones relacionadas con Amigos-de-amigos y esqueleto de PageRank.
 * Algunos métodos están completamente implementados,
 * mientras que otros contienen TODO para que el estudiante
 * practique la implementación.
 */

import java.util.*;
import java.util.stream.Collectors;
import edu.proyectos.redsocial.model.BaseEntity;
import edu.proyectos.redsocial.model.DetailEntity9;

public class AlgoritmoHelper9 {

    // Grafo: Usuario -> Conjunto de Amigos (Sin duplicados)
    private Map<String, Set<String>> grafo = new HashMap<>();

    public void limpiarGrafo() {
        grafo.clear();
    }
    
    public int getGrafoSize() {
        return grafo.size();
    }

    /**
     * Agrega una relación bidireccional (Amistad A-B implica B-A).
     */
    public void agregarAmistad(String u1, String u2) {
        grafo.computeIfAbsent(u1, k -> new HashSet<>()).add(u2);
        grafo.computeIfAbsent(u2, k -> new HashSet<>()).add(u1);
    }

    /**
     * ALGORITMO 1: Recomendación "Amigos de Amigos" (FoF)
     * Busca personas que no son mis amigos, pero son amigos de mis amigos.
     * Los ordena por "Fuerza de conexión" (cuántos amigos tenemos en común).
     * @param usuario El usuario para quien se busca la recomendación.
     * @return Una lista de Map.Entry<Usuario, ContadorDeAmigosComunes> ordenada.
     */
    public List<Map.Entry<String, Integer>> recomendarAmigos(String usuario) {
        if (!grafo.containsKey(usuario)) return Collections.emptyList();

        Set<String> misAmigos = grafo.get(usuario);
        Map<String, Integer> candidatos = new HashMap<>();

        // 1. Recorrer mis amigos
        for (String amigo : misAmigos) {
            Set<String> amigosDeMiAmigo = grafo.get(amigo);
            if (amigosDeMiAmigo == null) continue;

            // 2. Recorrer los amigos de mi amigo
            for (String candidato : amigosDeMiAmigo) {
                // El candidato soy yo, o ya somos amigos
                if (candidato.equals(usuario) || misAmigos.contains(candidato)) {
                    continue; 
                }
                // Contar cuántos amigos en común tiene conmigo
                candidatos.put(candidato, candidatos.getOrDefault(candidato, 0) + 1);
            }
        }

        // 3. Ordenar por el contador (fuerza de conexión) de mayor a menor
        return candidatos.entrySet().stream()
                .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                .collect(Collectors.toList());
    }

    /**
     * ALGORITMO 2: Esqueleto de PageRank (Simplificado para Grafos No Dirigidos)
     * Mide la "importancia" o popularidad de un nodo basándose en la cantidad y
     * calidad de sus enlaces entrantes.
     * @param iteraciones Número de veces que se recalcula el ranking (debe ser > 0).
     * @return Un mapa con Usuario -> Score de PageRank.
     */
    public Map<String, Double> calcularPageRank(int iteraciones) {
        if (grafo.isEmpty() || iteraciones <= 0) return Collections.emptyMap();
        
        Map<String, Double> ranks = new HashMap<>();
        int totalNodos = grafo.size();
        double valorInicial = 1.0 / totalNodos;
        double d = 0.85; // Damping factor (probabilidad de seguir navegando vs saltar)

        // 1. Inicialización
        for (String nodo : grafo.keySet()) {
            ranks.put(nodo, valorInicial);
        }

        // 2. Iteraciones de convergencia
        for (int i = 0; i < iteraciones; i++) {
            Map<String, Double> nuevosRanks = new HashMap<>();
            
            for (String nodoDestino : grafo.keySet()) {
                double sumaEntrante = 0.0;
                
                // Buscar quién apunta a 'nodoDestino' (En grafos no dirigidos, son sus vecinos)
                // Nota: En PageRank real es dirigido, aquí asumimos bidireccionalidad.
                for (Map.Entry<String, Set<String>> entry : grafo.entrySet()) {
                    String nodoOrigen = entry.getKey();
                    Set<String> vecinosOrigen = entry.getValue();
                    
                    if (vecinosOrigen.contains(nodoDestino)) {
                        // PR(v) / C(v): rank del origen dividido por el número de enlaces salientes
                        sumaEntrante += ranks.get(nodoOrigen) / vecinosOrigen.size();
                    }
                }
                
                // Fórmula PageRank: (1-d) + d * Suma(PR(v)/C(v))
                double nuevoValor = (1 - d) + (d * sumaEntrante);
                nuevosRanks.put(nodoDestino, nuevoValor);
            }
            ranks = nuevosRanks;
        }
        
        // Normalizar para que sumen 1 (opcional visualmente, pero matemático correcto)
        return ranks;
    }
    
    /**
     * TAREA DEL ESTUDIANTE: Búsqueda de usuarios por interés.
     *
     * Este método debe implementar la lógica para filtrar la lista de entidades
     * (datos) y devolver los nombres de los usuarios cuya descripción contenga
     * el término de búsqueda (ignorando mayúsculas/minúsculas).
     *
     * @param datos Lista de todas las entidades (usuarios).
     * @param termino El interés que se desea buscar (ej. "Deporte").
     * @return Una lista de nombres de usuarios que tienen ese interés.
     */
    public List<String> buscarUsuariosPorInteres(List<BaseEntity> datos, String termino) {
        List<String> resultados = new ArrayList<>();
        
        for (BaseEntity entidad : datos) {
             if (entidad instanceof DetailEntity9 detail) {
                 String descripcion = detail.getDescripcion().toLowerCase();
                 String terminoBuscado = termino.toLowerCase();

                 if (descripcion.contains(terminoBuscado)) {
                     resultados.add(entidad.getNombre());
                 }
             }
        }
        
        return resultados;
    }
}