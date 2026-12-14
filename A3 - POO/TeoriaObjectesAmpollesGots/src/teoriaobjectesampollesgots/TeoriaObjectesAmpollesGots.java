/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package teoriaobjectesampollesgots;

import Objectes.Ampolla;
import Objectes.Got;


/**
 *
 * @author mabardaji
 */
public class TeoriaObjectesAmpollesGots {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Ampolla bottle = new Ampolla();
        System.out.println("Botella recent creada-> " + bottle.getCapacitatTotal());
        Got glass = new Got();
        int botle1;


        bottle.setCapacitatTotal(500);
        System.out.println("Capacitat botella -> " + bottle.getCapacitatTotal());
        bottle.setmlActual(800);
        System.out.println("Ml que te la botella " + bottle.getmlActual());
        bottle.setmlActual(300);
       System.out.println("Ml que te la botella " + bottle.getmlActual());
        bottle.setmlActual(-100);
       System.out.println("-100 Ml que te la botella " + bottle.getmlActual());
       
       Ampolla normalBottle = new Ampolla(); //constructur buit
       Ampolla plasticBottle = new Ampolla(1500, "Plastic"); //constructor parametre
       
        System.out.println("normalBottle capacitat -> " + normalBottle.getCapacitatTotal());
        System.out.println("normaBottle material -> " + normalBottle.getMaterial());
        System.out.println("plastic capacitat -> " + plasticBottle.getCapacitatTotal());
        System.out.println("plasticbottle material -> " + plasticBottle.getMaterial());
       
    }
    
}
