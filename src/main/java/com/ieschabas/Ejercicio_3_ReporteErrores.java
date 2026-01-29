package com.ieschabas;
/**
 * Clase hecha que registra múltiples eventos, pero solo me interesan las descripciones de error únicas para generar un informe. El orden de los errores es irrelevante.
 * @author Deni
 * @version 1.0
 */
import java.util.HashSet;

public class Ejercicio_3_ReporteErrores {
    public static void main(String[] args) {

        // 1. Crear HashSet de String para almacenar errores únicos
        HashSet<String> erroresUnicos = new HashSet<>();

        // 2. Intentar agregar varios elementos (incluyendo duplicados)
        erroresUnicos.add("NullPointer");
        erroresUnicos.add("DB_Timeout");
        erroresUnicos.add("API_Error");
        erroresUnicos.add("NullPointer");     // ← duplicado → se ignora
        erroresUnicos.add("DB_Timeout");      // ← duplicado → se ignora

        // 3. Imprimir el tamaño final y todos los elementos
        System.out.println("Tamaño del conjunto (sin duplicados): " + erroresUnicos.size());
        System.out.println("\nErrores únicos registrados:");
        System.out.println("-----------------------------");

        // Opción 1: usando for-each (más limpio y recomendado)
        for (String error : erroresUnicos) {
            System.out.println(error);
        }

        // Opción 2: usando método toString() (orden no garantizado)
        // System.out.println(erroresUnicos);

        // 4. Verificar si existe un error específico
        String errorBuscado = "API_Error";
        if (erroresUnicos.contains(errorBuscado)) {
            System.out.println("\nEl error '" + errorBuscado + "' está presente en el conjunto.");
        } else {
            System.out.println("\nEl error '" + errorBuscado + "' NO se registró.");
        }

        // Bonus: verificar uno que no existe
        if (!erroresUnicos.contains("OutOfMemory")) {
            System.out.println("El error 'OutOfMemory' no está presente (como era de esperar).");
        }
    }
}
