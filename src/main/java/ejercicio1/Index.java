/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio1;

/**
 *
 * @author lu
 */
import java.util.Date;

public class Index {

    public static void main(String[] args) {
        System.out.println("=== PRUEBA DE RELACIONES ENTRE CLASES ===");

        // Crear objetos
        Titular titular = new Titular("Carlos Rodríguez", 42567891);
        Pasaporte pasaporte = new Pasaporte(745832169, new Date(), null, titular, 2034, "JPEG");

        // Establecer relación bidireccional
        titular.setPasaporte(pasaporte);

        // Verificar relaciones
        System.out.println("1. Relación Pasaporte -> Titular:");
        System.out.println("   Titular del pasaporte: " + pasaporte.getTitular().getNombre());

        System.out.println("\n2. Relación Titular -> Pasaporte:");
        System.out.println("   Pasaporte del titular: " + titular.getPasaporte().getNumero());

        System.out.println("\n3. Relación Pasaporte -> Foto:");
        System.out.println("   Formato de la foto: " + pasaporte.getFoto().getFormato());

        System.out.println("\n4. Verificación completa:");
        System.out.println("   Pasaporte: " + pasaporte);
        System.out.println("   Titular: " + titular);
        System.out.println("   Foto: " + pasaporte.getFoto());

        // Crear segunda instancia para demostrar funcionamiento múltiple
        System.out.println("\n=== SEGUNDA INSTANCIA ===");
        Foto foto2 = new Foto(5067, "BMP");
        Titular titular2 = new Titular("María Fernández", 35194728);
        Pasaporte pasaporte2 = new Pasaporte(391627485, new Date(), null, titular2, 5067, "BMP");
        titular2.setPasaporte(pasaporte2);

        System.out.println("Segundo titular: " + titular2.getNombre());
        System.out.println("Segundo pasaporte: " + pasaporte2.getNumero());
    }
}
