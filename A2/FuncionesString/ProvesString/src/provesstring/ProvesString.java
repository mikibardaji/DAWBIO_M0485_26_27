/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package provesstring;

/**
 *
 * @author mabardaji
 */
public class ProvesString {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String frase1 = "Hola que tal estas";
        String frase2 = "Hola que tal estas";
        System.out.println("frase1 " + frase1);
        System.out.println("frase2 " + frase2);
        //equalsIgnoreCAse 
        if (frase1.equalsIgnoreCase(frase2))
        {
            System.out.println("Iguales sin contar mayysculas");
        }
        else
        {
            System.out.println("Diferentes");
        }
        
        if (frase1.equals(frase2))
        {
            System.out.println("Iguales");
        }
        else
        {
            System.out.println("Diferentes.");
        }
        //contains 
        String frase3 = "stas";
        if (frase1.contains(frase3))
        {
            System.out.println("Si contiene " + frase3);
        }
        else
        {
            System.out.println("No contiene " + frase3);
        }
        if (frase1.endsWith(frase3))
        {
            System.out.println("frase1 termina con " + frase3);
        }
        else
        {
            System.out.println("frase1 no termina con " + frase3);
        }
        
        System.out.println("frase1 tiene " + frase1.length() + " caracteres... ");
        
        frase1 = "       Hola que tal estas      ";
        System.out.println(frase1);
        System.out.println("frase1 tiene " + frase1.length() + " caracteres... "); 
        String frase4 = frase1.trim(); //espacios por delante y detras
        System.out.println("frase4 tiene " + frase4.length() + " caracteres... "); 
    }
    
}
