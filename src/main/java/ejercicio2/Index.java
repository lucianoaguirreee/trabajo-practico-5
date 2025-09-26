/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio2;

/**
 *
 * @author lu
 */
import java.util.Date;

public class Index {

    public static void main(String[] args) {
        System.out.println("=== PRUEBA DE RELACIONES CELULAR - BATERÍA - USUARIO ===");

        // Crear objetos
        Bateria bateria = new Bateria("Li-Po Premium", 3500);
        Usuario usuario = new Usuario("Ana García", "35789012");
        Celular celular = new Celular("876543210987654", "Xiaomi", "Mi 13 Ultra", bateria);

        System.out.println("1. Objetos creados:");
        System.out.println("   Batería: " + bateria);
        System.out.println("   Usuario: " + usuario);
        System.out.println("   Celular: " + celular);

        // Establecer relaciones bidireccionales
        System.out.println("\n2. Estableciendo relaciones bidireccionales:");
        celular.setUsuario(usuario);
        usuario.setCelular(celular);

        // Verificar relaciones
        System.out.println("\n3. Verificación de relaciones:");
        System.out.println("   Relación Celular → Batería: " + celular.getBateria().getModelo());
        System.out.println("   Relación Celular → Usuario: " + celular.getUsuario().getNombre());
        System.out.println("   Relación Usuario → Celular: " + usuario.getCelular().getMarca());

        System.out.println("\n4. Estado final de los objetos:");
        System.out.println("   Celular: " + celular);
        System.out.println("   Usuario: " + usuario);
        System.out.println("   Batería: " + bateria);

        // Prueba con múltiples instancias
        System.out.println("\n=== SEGUNDA INSTANCIA ===");
        Bateria bateria2 = new Bateria("Graphene Max", 4500);
        Usuario usuario2 = new Usuario("Diego Morales", "42156789");
        Celular celular2 = new Celular("456789123456789", "OnePlus", "11 Pro", bateria2);

        celular2.setUsuario(usuario2);
        usuario2.setCelular(celular2);

        System.out.println("Segundo usuario: " + usuario2.getNombre());
        System.out.println("Segundo celular: " + celular2.getModelo());
        System.out.println("Segunda batería: " + bateria2.getCapacidad() + "mAh");
    }
}
