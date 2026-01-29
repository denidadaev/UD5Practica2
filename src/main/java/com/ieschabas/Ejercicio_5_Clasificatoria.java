package com.ieschabas;
/**
 * Clase hecha para poder mantener una tabla de clasificación de jugadores (por nombre) para un torneo. Los nombres deben ser únicos y deben listarse automáticamente en orden alfabético ascendente.
 * @author Deni
 * @version 1.0
 */
import java.util.TreeSet;

public class Ejercicio_5_Clasificatoria {
    public static void main(String[] args) {

        // 1. Crear TreeSet de String (mantiene unicidad + orden natural automático)
        TreeSet<String> clasificacionJugadores = new TreeSet<>();

        // 2. Agregar nombres (incluyendo duplicado intencional)
        clasificacionJugadores.add("Zoe");
        clasificacionJugadores.add("Ana");
        clasificacionJugadores.add("Carlos");
        clasificacionJugadores.add("David");
        clasificacionJugadores.add("Ana");   // ← duplicado → se ignora automáticamente

        // 3. Imprimir el conjunto completo → observamos orden y eliminación de duplicados
        System.out.println("Clasificación de jugadores (orden alfabético):");
        System.out.println("--------------------------------------------");

        int posicion = 1;
        for (String jugador : clasificacionJugadores) {
            System.out.println(posicion + "º  " + jugador);
            posicion++;
        }

        System.out.println("\nTotal de jugadores únicos: " + clasificacionJugadores.size());
        System.out.println();

        // 4. Usar métodos específicos de TreeSet para consultar extremos
        // first() → el menor elemento según el orden natural (alfabético ascendente)
        String lider = clasificacionJugadores.first();
        System.out.println("Jugador que encabeza la clasificación (primero alfabéticamente): "
                + lider);

        // Bonus: también podemos ver el último
        String ultimo = clasificacionJugadores.last();
        System.out.println("Jugador en última posición: " + ultimo);
    }
}
