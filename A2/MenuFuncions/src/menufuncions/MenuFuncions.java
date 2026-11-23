/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package menufuncions;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 *   0. Sortir. 
   1. Càlculs amb rectangles
   2. Càlculs amb triangles
 * @author mabardaji
 */
public class MenuFuncions {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int opcioMenu;
       
       boolean salida = false;
       
       do
       {
        mostrarMenu();
        opcioMenu = escollirOpcio(0,2);

         switch (opcioMenu) {
             case 0:
                 salida = true;
                 System.out.println("Adios");
                 break;
             case 1:// rectangles
                 rectangles();
                 break;
             case 2: //triangles

                 break;    
             default:
                 System.out.println("Opción no valida");
         }
       }while(!salida); // salida == false
       //System.out.println("has triat " + opcioMenu);
       //double altura = demanaDada("Altura");
       //double base = demanaDada("Base");
       
//        System.out.println("Area triangulo de 2,4 cm " 
//                + calcularAreaTriangulo(2, 4));
       
    }
    
    
    public static double calcularAreaRectangulo(double base, double altura)
    {
        double area = base * altura;
        return area;
    }

    public static double calcularAreaTriangulo(double base, double altura)
    {
        double area = (base * altura) / 2;
        return area; 
    }
    
    //Una funció per calcular el perimetre per cada una de les figures. Una per cada figura.
    public static double calcularPerimetreRectangle(double base, double altura)
    {
        double perimetre = (base *2) + (altura *2);
        return perimetre;
    }
    
    public static double calcularPerimetreTriangle(double base)
    {
        double perimetre = base * 3;
        return perimetre;
    }
    
    public static double demanaDada(String frase) {
        Scanner scan = new Scanner(System.in);
        boolean ok = false;
        double num = 0;
        do {
            try {
                System.out.print(frase + ": ");
                num = scan.nextDouble();
                scan.nextLine();
                ok = true;
            } catch (InputMismatchException e) {
                System.out.println("No es correcte");
                scan.nextLine();
            }
        } while (!ok);

        return num;
    }
    public static void mostrarMenu()
    {
        System.out.println("   0. Sortir. \n" +
        "   1. Càlculs amb rectangles\n" +
        "   2. Càlculs amb triangles");
    }
    
    public static int escollirOpcio(int limitInferior, int limitSuperior)
    {
        int opcio;
        Scanner sc = new Scanner(System.in);
        do{
            System.out.print("Quina opció vols("+
                    limitInferior + "," + limitSuperior +") ?: ");
            opcio = sc.nextInt();
        }while(opcio<limitInferior || opcio > limitSuperior);
        return opcio;
    }

    public static void rectangles() {
        double base, altura, perimetre , area;
        base = demanaDada("Introdueix la base del rectangle ");
        altura = demanaDada("Introdueix la altura del rectangle ");
        
        perimetre = calcularPerimetreRectangle(base, altura);
        area = calcularAreaRectangulo(base, altura);
        
        System.out.println("Area es " + area);
        System.out.println("Rectangulo es " + perimetre);
    }
    
}
