/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio11;

/**
 *
 * @author lu
 */
public class Index {
    public static void main(String[] args) {
        Artista artista = new Artista("AC/DC", "Rock");
        Cancion cancion = new Cancion("Thunderstruck", artista);
        Reproductor reproductor = new Reproductor();

        System.out.println("=== DEPENDENCIA DE USO - REPRODUCTOR ===");
        reproductor.reproducir(cancion); // Dependencia de uso
    }
}
