/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class Mascota {
    private final String Nombre;
    private final String Tipo;
    private final int Edad;

    public Mascota(String Nombre, String Tipo, int Edad) {
        this.Nombre = Nombre;
        this.Tipo = Tipo;
        this.Edad = Edad;
    }

    
    public String toString() {
        return "Mascota{" +
                "Nombre='" + Nombre + '\'' +
                ", Tipo='" + Tipo + '\'' +
                ", Edad=" + Edad +
                '}';
    }
}
