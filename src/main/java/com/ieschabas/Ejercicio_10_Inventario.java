package com.ieschabas;
/**
 * Clase hecha para recorrer todo el inventario para calcular la cantidad total y listar cada par clave-valor explícitamente.
 * @author Deni
 * @version 1.0
 */

import java.util.HashMap;
import java.util.Map;

public class Ejercicio_10_Inventario {
        public static void main(String[] args) {

            // 1. Crear HashMap <String, Integer> para el inventario
            HashMap<String, Integer> inventario = new HashMap<>();

            // Añadir al menos 4 productos
            inventario.put("P001", 45);   // Laptop HP
            inventario.put("P007", 120);  // Mouse inalámbrico
            inventario.put("P015", 28);   // Monitor 24"
            inventario.put("P023", 67);   // Teclado mecánico
            inventario.put("P042", 9);    // Webcam HD (bonus)

            // Variable para acumular el stock total
            int stockTotal = 0;

            // 2. & 3. Iterar usando entrySet() y Map.Entry
            System.out.println("Inventario actual:");
            System.out.println("───────────────────────────────");
            System.out.printf("%-8s  %-30s  %s%n", "Código", "Producto (ejemplo)", "Cantidad");
            System.out.println("──────────────────────────────────────────────────────────────");

            for (Map.Entry<String, Integer> entry : inventario.entrySet()) {
                String codigo = entry.getKey();
                Integer cantidad = entry.getValue();

                // a) Imprimir clave y valor
                System.out.printf("%-8s  %-30s  %d unidades%n",
                        codigo,
                        "Producto " + codigo,   // puedes reemplazar por nombre real si lo deseas
                        cantidad);

                // b) Acumular la cantidad para el total
                stockTotal += cantidad;
            }

            // 4. Imprimir el resultado final
            System.out.println("──────────────────────────────────────────────────────────────");
            System.out.println("Cantidad TOTAL en stock: " + stockTotal + " unidades");
            System.out.println("Número de productos diferentes: " + inventario.size());
        }
}

