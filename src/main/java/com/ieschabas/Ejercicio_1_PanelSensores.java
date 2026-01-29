package com.ieschabas;
/**
 * Clase hecha para poder acceder y modificar el estatus de cualquier sensor rápidamente por su posición.
 * @author Deni
 * @version 1.0
 */
import java.util.ArrayList;

public class Ejercicio_1_PanelSensores {
    public static void main(String[] args) {

        // 1. Crear ArrayList de String para los estados de los sensores
        ArrayList<String> estadosSensores = new ArrayList<>();

        // 2. Agregar los estados iniciales
        estadosSensores.add("OK");
        estadosSensores.add("ERROR");
        estadosSensores.add("OK");
        estadosSensores.add("WARNING");
        estadosSensores.add("OFFLINE");

        // 3. Imprimir el estado del cuarto sensor (índice 3)
        System.out.println("Estado del sensor 4: " + estadosSensores.get(3));

        // 4. Cambiar el estado del segundo sensor (índice 1) a "MAINTENANCE"
        estadosSensores.set(1, "MAINTENANCE");

        // 5. Recorrer e imprimir toda la lista + mostrar tamaño
        System.out.println("\nEstados actuales de los sensores:");
        System.out.println("--------------------------------");

        for (int i = 0; i < estadosSensores.size(); i++) {
            System.out.println("Sensor " + (i + 1) + ": " + estadosSensores.get(i));
        }

        // Mostrar cantidad total de elementos
        System.out.println("\nTotal de sensores: " + estadosSensores.size());
    }
}
