/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio4;

/**
 *
 * @author lu
 */

public class Index {

    public static void main(String[] args) {
        System.out.println("=== PRUEBA DE RELACIONES TARJETA - CLIENTE - BANCO ===");

        // Crear objetos
        Banco banco = new Banco("Banco Galicia", "30-11111111-1");
        Cliente cliente = new Cliente("Juan Pérez", "40123456");
        TarjetaDeCredito tarjeta = new TarjetaDeCredito("4567-8901-2345-6789", "03/27", banco);

        System.out.println("1. Objetos creados:");
        System.out.println("   Banco: " + banco);
        System.out.println("   Cliente: " + cliente);
        System.out.println("   Tarjeta: " + tarjeta);

        // Establecer relaciones bidireccionales
        System.out.println("\n2. Estableciendo relaciones bidireccionales:");
        tarjeta.setCliente(cliente);
        cliente.setTarjeta(tarjeta);

        // Verificar relaciones
        System.out.println("\n3. Verificación de relaciones:");
        System.out.println("   Relación Tarjeta → Cliente: " + tarjeta.getCliente().getNombre());
        System.out.println("   Relación Cliente → Tarjeta: " + cliente.getTarjeta().getNumero());
        System.out.println("   Relación Tarjeta → Banco: " + tarjeta.getBanco().getNombre());
        System.out.println("   CUIT del banco: " + tarjeta.getBanco().getCuit());
        System.out.println("   Fecha vencimiento: " + tarjeta.getFechaVencimiento());

        System.out.println("\n4. Estado final de los objetos:");
        System.out.println("   Tarjeta: " + tarjeta);
        System.out.println("   Cliente: " + cliente);
        System.out.println("   Banco: " + banco);

        // Prueba con múltiples instancias
        System.out.println("\n=== SEGUNDA INSTANCIA ===");
        Banco banco2 = new Banco("Banco BBVA", "30-22222222-2");
        Cliente cliente2 = new Cliente("María González", "38654321");
        TarjetaDeCredito tarjeta2 = new TarjetaDeCredito("1111-2222-3333-4444", "09/28", banco2);

        tarjeta2.setCliente(cliente2);
        cliente2.setTarjeta(tarjeta2);

        System.out.println("Segundo cliente: " + cliente2.getNombre());
        System.out.println("Segunda tarjeta: " + tarjeta2.getNumero());
        System.out.println("Segundo banco: " + banco2.getNombre());
    }
}
