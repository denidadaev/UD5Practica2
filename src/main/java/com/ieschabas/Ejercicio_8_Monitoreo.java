package com.ieschabas;
/**
 * Clase hecha para poder registrar el uso de CPU (valor: Double) por parte de varios procesos (clave: String que representa el nombre del proceso). Quiere que los procesos se ordenen y listen automáticamente según el nombre del proceso.
 * @author Deni
 * @version 1.0
 */
import java.util.TreeMap;

public class Ejercicio_8_Monitoreo {
    public static void main(String[] args) {

        // 1. Crear TreeMap <String, Double> → ordena automáticamente por clave (orden natural)
        TreeMap<String, Double> usoCPU = new TreeMap<>();

        // 2. Agregar los procesos y su uso de CPU
        usoCPU.put("Explorer", 15.3);
        usoCPU.put("System", 5.0);
        usoCPU.put("Antivirus", 2.1);
        usoCPU.put("ServiceHost", 35.8);

        // 3. Imprimir el mapa completo → las claves aparecen ordenadas alfabéticamente
        System.out.println("Uso de CPU por proceso (ordenado por nombre):");
        System.out.println("--------------------------------------------");

        for (var entry : usoCPU.entrySet()) {
            System.out.printf("%-12s : %5.1f%%%n", entry.getKey(), entry.getValue());
        }

        System.out.println("\nTotal de procesos monitoreados: " + usoCPU.size());
        System.out.println();

        // 4. Encontrar procesos inmediatamente antes y después de "System"
        String claveReferencia = "System";

        // floorKey → la clave mayor o igual que la referencia (la más cercana por la izquierda)
        String anterior = usoCPU.floorKey(claveReferencia);
        // ceilingKey → la clave menor o igual que la referencia (la más cercana por la derecha)
        String siguiente = usoCPU.ceilingKey(claveReferencia);

        // Pero para encontrar estrictamente ANTES y DESPUÉS, usamos lowerKey y higherKey
        String inmediatamenteAntes = usoCPU.lowerKey(claveReferencia);
        String inmediatamenteDespues = usoCPU.higherKey(claveReferencia);

        System.out.println("Referencia: \"" + claveReferencia + "\"");
        if (inmediatamenteAntes != null) {
            System.out.printf("Proceso inmediatamente ANTES de '%s' → %s (%.1f%%)%n",
                    claveReferencia, inmediatamenteAntes, usoCPU.get(inmediatamenteAntes));
        } else {
            System.out.println("No hay ningún proceso antes de '" + claveReferencia + "'");
        }

        if (inmediatamenteDespues != null) {
            System.out.printf("Proceso inmediatamente DESPUÉS de '%s' → %s (%.1f%%)%n",
                    claveReferencia, inmediatamenteDespues, usoCPU.get(inmediatamenteDespues));
        } else {
            System.out.println("No hay ningún proceso después de '" + claveReferencia + "'");
        }
    }
}