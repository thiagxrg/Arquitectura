/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patrones.iterator.observer;

import java.util.ArrayList;

/**
 *
 * @author thiag
 */


public class Equipo {

    private ArrayList<Jugador> jugadores = new ArrayList<>();
    private ArrayList<Observador> observadores = new ArrayList<>();

    public void agregarJugador(Jugador jugador) {
    jugadores.add(jugador);
    notificarObservadores("Nuevo jugador fichado: " + jugador.getNombre());
}

    public void agregarObservador(Observador observador) {
    observadores.add(observador);
}

    public void notificarObservadores(String mensaje) {
    for (Observador observador : observadores) {
        observador.actualizar(mensaje);
    }
}

    public IteradorJugador crearIterador() {
        return new IteradorEquipo(jugadores);
    }
}
