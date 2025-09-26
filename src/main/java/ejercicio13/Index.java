/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio13;

/**
 *
 * @author lu
 */
public class Index {
    public static void main(String[] args) {
        Usuario usuario = new Usuario("Juan Pérez", "juan.perez@gmail.com");
        GeneradorQR generador = new GeneradorQR();

        System.out.println("=== DEPENDENCIA DE CREACIÓN - GENERADOR QR ===");
        generador.generar("https://www.google.com", usuario); // Dependencia de creación
    }
}
