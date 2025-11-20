/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import modelo.Mascota;

public class AdministrarMascota {

    private int contador;
    private Mascota[] listaMascotas;

    public AdministrarMascota(int tamano) {
        listaMascotas = new Mascota[tamano];
        contador = 0;
    }

    public void agregarMascota(Mascota mascota) {
        if (contador < listaMascotas.length) {
            listaMascotas[contador] = mascota;
            contador++;
        } else {
            System.out.println("No se pueden agregar más mascotas.");
        }
    }

    public Mascota[] getListaMascotas() {
        return listaMascotas;
    }
}

