package com.ieschabas;
/**
 * Clase hecha para poder almacenar el identificador de usuario (Integer) y su nombre de sesión (String). La consulta debe ser ultrarrápida usando el ID.
 * @author Deni
 * @version 1.0
 */
import java.util.HashMap;

public class Ejercicio_6_UsuariosCache {
    public static void main(String[] args) {

        // 1. Crear HashMap con clave Integer y valor String
        HashMap<Integer, String> usuariosConectados = new HashMap<>();

        // 2. Agregar pares clave-valor (observa qué pasa con la clave duplicada)
        usuariosConectados.put(101, "admin_user");
        usuariosConectados.put(205, "guest_user");
        usuariosConectados.put(101, "super_admin");  // ← SOBREESCRIBE el valor anterior

        // 3. Recuperar e imprimir el valor asociado a la clave 101
        // (Ahora solo existe UN valor por clave → el último insertado gana)
        String nombre101 = usuariosConectados.get(101);
        System.out.println("Nombre asociado al ID 101: " + nombre101);

        // Alternativa: getOrDefault (útil si la clave podría no existir)
        // String nombre = usuariosConectados.getOrDefault(101, "Usuario desconocido");

        // 4. Verificar si el ID 205 sigue conectado
        Integer idBuscado = 205;
        if (usuariosConectados.containsKey(idBuscado)) {
            System.out.println("El usuario con ID " + idBuscado + " está conectado.");
            System.out.println("   → Nombre: " + usuariosConectados.get(idBuscado));
        } else {
            System.out.println("El usuario con ID " + idBuscado + " NO está conectado.");
        }

        // Bonus: mostrar el contenido completo del mapa para verificar
        System.out.println("\nUsuarios conectados actualmente:");
        System.out.println("--------------------------------");
        for (var entry : usuariosConectados.entrySet()) {
            System.out.println("ID: " + entry.getKey() + " → " + entry.getValue());
        }

        System.out.println("\nTamaño del caché: " + usuariosConectados.size());
    }
}
