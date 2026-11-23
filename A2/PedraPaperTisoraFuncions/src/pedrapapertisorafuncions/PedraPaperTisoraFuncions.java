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
        int jugadaHumano, jugadaMaquina, quienGana, puntosHumano=0, puntosMaquina=0;
        
        do{
            jugadaHumano = jugada();
            jugadaMaquina = jugadaOrdenador();

            impJugada("Has jugado ", jugadaHumano);
            impJugada("La maquina juega ", jugadaMaquina);

            quienGana = ganador(jugadaHumano, jugadaMaquina);

            impGanador(quienGana);
            if (quienGana==1) //huma
            {
                puntosHumano = aumentarMarcador(puntosHumano);
            }
            else if (quienGana==2) //huma
            {
                puntosMaquina = aumentarMarcador(puntosMaquina);
            }

            marcador(puntosHumano, puntosMaquina);
            
        }while(seguirJugando(puntosHumano, puntosMaquina));
        
        if (puntosHumano==3)
        {
            System.out.println("Has ganado la partida");
        }
        else
        {
            System.out.println("LOOOOSEEERR");
        }
        
        
        //System.out.println("Jugada final " + jugada());
        //System.out.println("Maquina tira " + jugadaOrdenador());
        //impJugada("XXXXXX ", 3);
        //impGanador(2);
//        marcador(3, 2);
        //System.out.println("puntos " + aumentarMarcador(3));
        //System.out.println("TIJERA, PAPEL " + ganador(2, 2) );
        //System.out.println("sigo jugando 3,2" + seguirJugando(3, 3));
        
    }
    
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

