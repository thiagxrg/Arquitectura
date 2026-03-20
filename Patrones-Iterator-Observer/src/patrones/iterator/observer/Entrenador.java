/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patrones.iterator.observer;

/**
 *
 * @author thiag
 */
public class Entrenador implements Observador {

    public void actualizar(String mensaje) {
        System.out.println("Entrenador recibe aviso: " + mensaje);
    }
}
