/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import modelo.Mascota;

public class Reporte {

    public static String ReporteMascotas(Mascota[] mascotas) {
        String reporte = "---- REPORTE DE MASCOTAS ----\n";

        for (Mascota m : mascotas) {
            if (m != null) {
                reporte += m.toString() + "\n";
            }
        }

        return reporte;
    }
}
