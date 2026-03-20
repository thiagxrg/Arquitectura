/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patrones.iterator.observer;

/**
 *
 * @author thiag
 */

public class Main {
    public static void main(String[] args) {

        Equipo equipo = new Equipo();
        //Observer
        equipo.agregarObservador(new Entrenador());
        equipo.agregarObservador(new Directiva());
        
        
        //Iterator
        equipo.agregarJugador(new Jugador("Messi",38,50));
        equipo.agregarJugador(new Jugador("Haaland",24,35));
        equipo.agregarJugador(new Jugador("Mbappe",28,23));

        IteradorJugador iterador = equipo.crearIterador();

        while (iterador.hasNext()) {
            Jugador j = iterador.next();
            System.out.println(j.getNombre() + j.getEdad());
            
        }
    }
}

