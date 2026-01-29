package com.ieschabas;
/**
 * Clase hecha para gestionar el historial de comandos en un shell, donde los comandos nuevos se añaden al final, pero las tareas de alta prioridad (URGENTE) se insertan al principio.
 * @author Deni
 * @version 1.0
 */
import java.util.LinkedList;

public class Ejercicio_2_HistorialShell {
    public static void main(String[] args) {

        // 1. Crear LinkedList de String para el historial de comandos
        LinkedList<String> historialComandos = new LinkedList<>();

        // 2. Agregar comandos al final (como haría un shell normal)
        historialComandos.addLast("ls -l");       // o simplemente .add()
        historialComandos.addLast("cd /home");

        System.out.println("Historial inicial (después de agregar al final):");
        System.out.println(historialComandos);
        System.out.println("Tamaño: " + historialComandos.size());
        System.out.println();

        // 3. Comando urgente → insertar al principio
        historialComandos.addFirst("shutdown -r now");

        System.out.println("Historial tras agregar comando URGENTE al inicio:");
        System.out.println(historialComandos);
        System.out.println("Tamaño: " + historialComandos.size());
        System.out.println();

        // 4. Extraer y eliminar el comando MÁS ANTIGUO (el primero que entró → FIFO)
        // poll() devuelve null si la lista está vacía, removeFirst() lanza excepción
        String comandoAntiguo = historialComandos.pollFirst();  // o removeFirst()

        System.out.println("Comando extraído (el más antiguo): " + comandoAntiguo);

        // 5. Mostrar resultado final
        System.out.println("\nHistorial después de extraer el comando más antiguo:");
        System.out.println(historialComandos);
        System.out.println("Tamaño: " + historialComandos.size());
    }
}
