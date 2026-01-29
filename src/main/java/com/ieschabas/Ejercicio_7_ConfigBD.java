package com.ieschabas;
/**
 * Clase hecha para poder registrar las propiedades de un objeto de configuración (clave: nombre de la propiedad, valor: su contenido). Es vital que, cuando se itere sobre estas propiedades, se respete el orden en que fueron definidas en el archivo de configuración.
 * @author Deni
 * @version 1.0
 */
import java.util.LinkedHashMap;
import java.util.Map;

public class Ejercicio_7_ConfigBD {
    public static void main(String[] args) {

        // 1. Crear LinkedHashMap <String, String> → mantiene el orden de inserción
        LinkedHashMap<String, String> propiedadesBD = new LinkedHashMap<>();

        // 2. Agregar las propiedades en el orden deseado
        propiedadesBD.put("driver", "jdbc.Driver");
        propiedadesBD.put("url", "localhost:3306");
        propiedadesBD.put("user", "root");
        propiedadesBD.put("password", "12345");

        // 3. Recorrer e imprimir respetando el orden de inserción
        System.out.println("Propiedades de conexión (orden de inserción):");
        System.out.println("--------------------------------------------");

        for (Map.Entry<String, String> entry : propiedadesBD.entrySet()) {
            System.out.printf("%-10s : %s%n", entry.getKey(), entry.getValue());
        }

        System.out.println("\nTamaño: " + propiedadesBD.size());
        System.out.println();

        // 4. Modificar el valor de la clave "url"
        propiedadesBD.put("url", "jdbc:mysql://prod-db-server:3306/miapp");

        // Volver a imprimir para verificar el orden
        System.out.println("Después de modificar 'url':");
        System.out.println("-----------------------------");

        for (Map.Entry<String, String> entry : propiedadesBD.entrySet()) {
            System.out.printf("%-10s : %s%n", entry.getKey(), entry.getValue());
        }

        System.out.println("\nTamaño: " + propiedadesBD.size());
    }
}
