package com.ieschabas;
/**
 * Clase hecha para poder implementar una lista de filtros que un usuario aplicó a una base de datos. Los filtros deben ser únicos, pero deben procesarse en el orden exacto en que fueron seleccionados.
 * @author Deni
 * @version 1.0
 */
import java.util.LinkedHashSet;

public class Ejercicio_4_FiltrosAplicados {
    public static void main(String[] args) {

        // 1. Crear LinkedHashSet de String (mantiene orden de inserción + unicidad)
        LinkedHashSet<String> filtrosAplicados = new LinkedHashSet<>();

        // 2. Agregar filtros en el orden indicado (con duplicados intencionales)
        filtrosAplicados.add("FECHA");
        filtrosAplicados.add("CLIENTE");
        filtrosAplicados.add("FECHA");     // ← duplicado → se ignora
        filtrosAplicados.add("PRODUCTO");
        filtrosAplicados.add("CLIENTE");   // ← duplicado → se ignora

        // 3. Recorrer e imprimir los elementos
        System.out.println("Filtros aplicados (en orden de inserción):");
        System.out.println("----------------------------------------");

        int posicion = 1;
        for (String filtro : filtrosAplicados) {
            System.out.println(posicion + ") " + filtro);
            posicion++;
        }

        // Información adicional útil
        System.out.println("\nCantidad de filtros únicos: " + filtrosAplicados.size());
        System.out.println("¿Contiene 'PRODUCTO'? " + filtrosAplicados.contains("PRODUCTO"));
    }
}
