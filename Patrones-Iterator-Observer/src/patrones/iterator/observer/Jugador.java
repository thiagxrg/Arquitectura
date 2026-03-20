/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package patrones.iterator.observer;

/**
 *
 * @author thiag
 */
public class Jugador {
    private String nombre;
    private int edad;
    private int goles;

    public Jugador(String nombre, int edad, int goles) {
        this.nombre = nombre;
        this.edad = edad;
        this.goles = goles;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public int getGoles() {
        return goles;
    }
}

