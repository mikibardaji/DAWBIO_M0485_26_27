/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pruebaspunto;

import Objectes.Punto;

/**
 *
 * @author mabardaji
 */
public class PruebasPunto {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Punto p1 = new Punto(0, 0);
        Punto p2 = new Punto(2, 7);
        Punto p3 = new Punto();
        
        p1.setX(5);
        p1.imprime();
        p2.imprime();
        p3.imprime();
        
        p1.setXY(10, 10);
        p1.imprime();
        p1.desplaza(2, 3);
        p1.imprime();
        
        double distancia = p1.distancia(p2);
        System.out.println("distancia " + distancia);
    }
    
}
