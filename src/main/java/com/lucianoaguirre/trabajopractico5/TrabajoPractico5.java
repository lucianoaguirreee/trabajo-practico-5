/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.lucianoaguirre.trabajopractico5;

import java.util.Scanner;

/**
 *
 * @author lu
 */
public class TrabajoPractico5 {

    public static void main(String[] args) {
        System.setProperty("file.encoding", "UTF-8");
        System.setProperty("console.encoding", "UTF-8");
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== TRABAJO PRÁCTICO 5 - MENÚ PRINCIPAL ===");
            System.out.println("01. Ejercicio 01");
            System.out.println("02. Ejercicio 02");
            System.out.println("03. Ejercicio 03");
            System.out.println("04. Ejercicio 04");
            System.out.println("05. Ejercicio 05");
            System.out.println("06. Ejercicio 06");
            System.out.println("07. Ejercicio 07");
            System.out.println("08. Ejercicio 08");
            System.out.println("09. Ejercicio 09");
            System.out.println("10. Ejercicio 10");
            System.out.println("11. Ejercicio 11");
            System.out.println("12. Ejercicio 12");
            System.out.println("13. Ejercicio 13");
            System.out.println("14. Ejercicio 14");
            System.out.println("00. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    ejecutarEjercicio1();
                    break;
                case 2:
                    ejecutarEjercicio2();
                    break;
                case 3:
                    ejecutarEjercicio3();
                    break;
                case 4:
                    ejecutarEjercicio4();
                    break;
                case 5:
                    ejecutarEjercicio5();
                    break;
                case 6:
                    ejecutarEjercicio6();
                    break;
                case 7:
                    ejecutarEjercicio7();
                    break;
                case 8:
                    ejecutarEjercicio8();
                    break;
                case 9:
                    ejecutarEjercicio9();
                    break;
                case 10:
                    ejecutarEjercicio10();
                    break;
                case 11:
                    ejecutarEjercicio11();
                    break;
                case 12:
                    ejecutarEjercicio12();
                    break;
                case 13:
                    ejecutarEjercicio13();
                    break;
                case 14:
                    ejecutarEjercicio14();
                    break;
                case 0:
                    System.out.println("¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción inválida. Intente nuevamente.");
            }

            if (opcion != 0) {
                System.out.println("\nPresione Enter para continuar...");
                scanner.nextLine(); // Consume el newline
                scanner.nextLine(); // Wait for Enter
            }

        } while (opcion != 0);

        scanner.close();
    }

    private static void ejecutarEjercicio1() {
        ejercicio1.Index.main(new String[]{});
    }

    private static void ejecutarEjercicio2() {
        ejercicio2.Index.main(new String[]{});
    }

    private static void ejecutarEjercicio3() {
        ejercicio3.Index.main(new String[]{});
    }

    private static void ejecutarEjercicio4() {
        ejercicio4.Index.main(new String[]{});
    }

    private static void ejecutarEjercicio5() {
        ejercicio5.Index.main(new String[]{});
    }

    private static void ejecutarEjercicio6() {
        ejercicio6.Index.main(new String[]{});
    }

    private static void ejecutarEjercicio7() {
        ejercicio7.Index.main(new String[]{});
    }

    private static void ejecutarEjercicio8() {
        ejercicio8.Index.main(new String[]{});
    }

    private static void ejecutarEjercicio9() {
        ejercicio9.Index.main(new String[]{});
    }

    private static void ejecutarEjercicio10() {
        ejercicio10.Index.main(new String[]{});
    }

    private static void ejecutarEjercicio11() {
        ejercicio11.Index.main(new String[]{});
    }

    private static void ejecutarEjercicio12() {
        ejercicio12.Index.main(new String[]{});
    }

    private static void ejecutarEjercicio13() {
        ejercicio13.Index.main(new String[]{});
    }

    private static void ejecutarEjercicio14() {
        ejercicio14.Index.main(new String[]{});
    }
}
