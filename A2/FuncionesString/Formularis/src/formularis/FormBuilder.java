/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package formularis;

import java.util.Scanner;

/**
 *
 * @author mabardaji
 */
public class FormBuilder {
    //NO TE MAIN!!!!!!!
    public static void mostrarTitol(String titulo)
    {
        System.out.println(titulo.toUpperCase()); //System.out.println(titulo.toLowerCase());        
        int numCaracters = titulo.length();
        for (int i = 1; i <= numCaracters; i++) {
            System.out.print("=");
        }
        System.out.println("");         //salt de linea
    }
    
    public static void imprimirLinies(int num)
    {
        for (int i = 0; i < num; i++) {
            System.out.print("-");
        }
        System.out.println("");         //salt de linea
    }
    
    public static String validarCampAlfanumeric(String descripcio)
    { //es que informi algun camp, i que no estigui amb blanc
        Scanner sc = new Scanner (System.in);
        String resposta;
        do
        {
            System.out.print(descripcio + ": ");
            resposta = sc.nextLine();
            resposta = resposta.trim(); //elimino espais
            if (resposta.isEmpty())
            {
                System.out.println("No es pot deixar amb blanc");
            }
        }while(resposta.isEmpty());
        return resposta;
    }
    
    public static String validarEmails(String titol)
    {
        Scanner sc = new Scanner (System.in);
        String resposta;
        boolean error=false;
        do
        {
            System.out.print(titol + ": ");
            resposta = sc.nextLine();
            resposta = resposta.trim();
            if (!resposta.endsWith(".com")
                && !resposta.endsWith(".es")
                && !resposta.endsWith(".cat"))
            {
                System.out.println("No te terminació correcta");
                error = true;
            }
            else if (!resposta.contains("@"))
            {
                System.out.println("No conté un @");
                error = true;
            }

        }while(error); //error==true
        return resposta;
        
    }
}
