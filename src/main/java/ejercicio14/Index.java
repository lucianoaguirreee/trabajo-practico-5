/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio14;

/**
 *
 * @author lu
 */
public class Index {
    public static void main(String[] args) {
        Proyecto proyecto = new Proyecto("Película Acción", 95);
        EditorVideo editor = new EditorVideo();

        System.out.println("=== DEPENDENCIA DE CREACIÓN - EDITOR VIDEO ===");
        editor.exportar("MOV", proyecto); // Dependencia de creación

        System.out.println("\n=== SEGUNDA EXPORTACIÓN ===");
        editor.exportar("WMV", proyecto); // Otra dependencia de creación
    }
}
