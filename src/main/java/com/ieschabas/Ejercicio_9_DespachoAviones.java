package com.ieschabas;
/**
 * Clase hecha para modelar un sistema de despacho de aviones. La prioridad se define por el tiempo estimado de despegue (menor tiempo = mayor prioridad).
 * @author Deni
 * @version 1.0
 */
import java.util.PriorityQueue;

public class Ejercicio_9_DespachoAviones {
    public static void main(String[] args) {

        // 1. Crear PriorityQueue de Integer (por defecto: menor valor = mayor prioridad)
        PriorityQueue<Integer> tiemposDespegue = new PriorityQueue<>();

        // 2. Agregar los tiempos estimados de despegue (en minutos)
        tiemposDespegue.offer(80);
        tiemposDespegue.offer(10);
        tiemposDespegue.offer(45);
        tiemposDespegue.offer(120);
        tiemposDespegue.offer(5);

        // Mostrar el estado inicial (el orden interno NO es relevante)
        System.out.println("Tiempos agregados (orden de inserción): 80, 10, 45, 120, 5");
        System.out.println("Tamaño de la cola: " + tiemposDespegue.size());
        System.out.println("Próximo a despegar (peek): " + tiemposDespegue.peek() + " min\n");

        // 3. Extraer y mostrar elementos por prioridad usando poll()
        System.out.println("Orden de despegue (extraídos con poll()):");
        System.out.println("---------------------------------------");

        while (!tiemposDespegue.isEmpty()) {
            Integer tiempo = tiemposDespegue.poll();
            System.out.println("Despegue autorizado → " + tiempo + " minutos");
        }

        System.out.println("\nCola vacía. Tamaño final: " + tiemposDespegue.size());
    }
}
