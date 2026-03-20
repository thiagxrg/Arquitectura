/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patrones.iterator.observer;

/**
 *
 * @author thiag
 */
import java.util.ArrayList;

public class IteradorEquipo implements IteradorJugador {

    private ArrayList<Jugador> jugadores;
    private int posicion = 0;

    public IteradorEquipo(ArrayList<Jugador> jugadores) {
        this.jugadores = jugadores;
    }

    @Override
    public boolean hasNext() {
        return posicion < jugadores.size();
    }

    @Override
    public Jugador next() {
        return jugadores.get(posicion++);
    }
}
