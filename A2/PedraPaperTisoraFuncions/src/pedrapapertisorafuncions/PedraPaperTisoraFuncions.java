/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pedrapapertisorafuncions;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author mabardaji
 */
public class PedraPaperTisoraFuncions {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //System.out.println("Jugada final " + jugada());
        //System.out.println("Maquina tira " + jugadaOrdenador());
        //impJugada("XXXXXX ", 3);
        //impGanador(2);
//        marcador(3, 2);
        //System.out.println("puntos " + aumentarMarcador(3));
        //System.out.println("TIJERA, PAPEL " + ganador(2, 2) );
        System.out.println("sigo jugando 3,2" + seguirJugando(3, 3));
        
    }
    
    public static boolean seguirJugando(int puntoJ1, int puntoJ2)
    {
        if (puntoJ1>=3 || puntoJ2>=3)
        {
            return false;
        }
        else
        {
         return true;       
                }
    }
    public static int ganador(int choosePlayer1, int choosePlayer2)
    {
        final int PIEDRA = 0;
        final int PAPEL = 1;
        final int TIJERA = 2;
        if (choosePlayer1 == choosePlayer2)
        {
            return 0;
        }
        else if ( (choosePlayer1 == PIEDRA && choosePlayer2 == TIJERA)
                || (choosePlayer1 == PAPEL && choosePlayer2 == PIEDRA )
                || (choosePlayer1 == TIJERA && choosePlayer2 == PAPEL ))
        {
            return 1;
        }
        else
        {
            return 2;
        }
    }
    
    public static int aumentarMarcador(int score)
    {
        score++;
        return score;
    }
    public static void marcador(int pointPlayer1, int pointPlayer2)
    {
        System.out.println("***********************");
        System.out.println("Jugador 1: " + pointPlayer1);
        System.out.println("Maquina  : " + pointPlayer2);
        System.out.println("***********************");
    }
    
    public static void impGanador(int ganador)
    {
        switch (ganador) {
            case 0:
                System.out.println("Empate");
                break;
            case 1:
                System.out.println("Has ganado....");
                break;
            case 2:
                System.out.println("El ordenador ha ganado....");
                break;    
            default:
                System.out.println("Opcion incorrecta... ");
                break;    
        }
    }
    
    public static int jugada()
    {
        Scanner sc = new Scanner(System.in);
        int eleccion;
        do
        {
            System.out.print("Que sacas (0 piedra, 1 papel, 2 tijera): ");
            eleccion = sc.nextInt();
            if (eleccion <0 || eleccion > 2)
            {
                System.out.println("Numero no valido " + eleccion);
            }
        //}while(eleccion != 0 && eleccion !=1 && eleccion !=2);
        }while(eleccion <0 || eleccion > 2);
        return eleccion;
    }
    
    public static int jugadaOrdenador()
    {
        Random aleatorio = new Random();
        int opcion = aleatorio.nextInt(3); //0,1,2  nextInt(0,3)
        return opcion;
    }
    
    
    public static void impJugada(String quienJuega, int choose)
    {
        System.out.print(quienJuega);
        switch (choose) {
            case 0:
                System.out.println(" Piedra");
                break;
            case 1:
                System.out.println(" Papel");
                break;
            case 2:
                System.out.println(" Tijera");
                break;
            default:
                System.out.println(" Opcion no valida");
                break;
        }
    }
    
    
}

