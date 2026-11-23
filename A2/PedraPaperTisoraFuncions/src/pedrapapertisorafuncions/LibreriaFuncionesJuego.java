/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedrapapertisorafuncions;

import pedrapapertisorafuncions.*;
import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author mabardaji
 */
public class LibreriaFuncionesJuego {
    
    /**
     * Si alguno ha llegado a 3 la funció dira que no debemos jugar más (false)
     * sino true
     * @param puntoJ1
     * @param puntoJ2
     * @return true/false
     */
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
    
    /**
     * Decide en función de la jugada quien ha ganado
     * @param choosePlayer1 jugada del primer jugador
     * @param choosePlayer2 jugada del segundo jugador
     * @return 0 empate, 1 gana el 1 y 2 gana el 2
     */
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
    
    /**
     * Aumenta la puntuació en 1
     * @param score
     * @return nueva puntuación
     */
    public static int aumentarMarcador(int score)
    {
        score++;
        return score;
    }
    
    /**
     * Muestra la puntuación de los dos jugadores por consola
     * @param pointPlayer1 puntuación del j1
     * @param pointPlayer2 puntuación del J2
     */
    public static void marcador(int pointPlayer1, int pointPlayer2)
    {
        System.out.println("***********************");
        System.out.println("Jugador 1: " + pointPlayer1);
        System.out.println("Maquina  : " + pointPlayer2);
        System.out.println("***********************");
    }
    
    /**
     * Muestra por consola quien ha ganado
     * @param ganador valor uqe marcara quien ha ganado
     */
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
