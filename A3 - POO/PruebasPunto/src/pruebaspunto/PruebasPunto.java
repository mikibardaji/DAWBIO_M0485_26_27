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
        //Punto p1 = new Punto() al definir un constructor con parametros el vacio deja de existir
        Punto p1 = new Punto(0, 0);
        Punto p2 = new Punto(2, 7);
        Punto p3 = new Punto(3,3);
        
        
//        p1.x = 0; al deixar de ser public (A3) aixo ja no val
//        p1.y = 0;
//        p2.x = 2;
//        p2.y = 7;

//       System.out.println("(" + p1.x + "," + p1.y + ")");
                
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
