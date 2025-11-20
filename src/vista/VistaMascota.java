/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import java.util.Scanner;
import controlador.AdministrarMascota;
import controlador.Reporte;
import modelo.Mascota;

public class VistaMascota {

    private final Scanner scanner;
    private final AdministrarMascota administrador;

    public VistaMascota() {
        scanner = new Scanner(System.in);
        administrador = new AdministrarMascota(10);
    }

    public void mostrarMenu() {
        int opcion = 0;

        do {
            System.out.println("\n----- MENU -----");
            System.out.println("1. Agregar Mascota");
            System.out.println("2. Imprimir Reporte");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1 -> agregarMascota();
                case 2 -> imprimirReporte();
                case 3 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 3);
    }

    private void agregarMascota() {
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Tipo: ");
        String tipo = scanner.nextLine();

        System.out.print("Edad: ");
        int edad = scanner.nextInt();
        scanner.nextLine();

        Mascota mascota = new Mascota(nombre, tipo, edad);
        administrador.agregarMascota(mascota);

        System.out.println("Mascota agregada correctamente.");
    }

    private void imprimirReporte() {
        System.out.println(Reporte.ReporteMascotas(administrador.getListaMascotas()));
    }

    public static void main(String[] args) {
        VistaMascota vista = new VistaMascota();
        vista.mostrarMenu();
    }
}

