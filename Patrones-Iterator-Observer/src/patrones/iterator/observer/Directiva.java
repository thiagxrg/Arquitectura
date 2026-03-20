/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patrones.iterator.observer;

/**
 *
 * @author thiag
 */
public class Directiva implements Observador {

    @Override
    public void actualizar(String mensaje) {
        System.out.println("Directiva recibe aviso: " + mensaje);
    }
}