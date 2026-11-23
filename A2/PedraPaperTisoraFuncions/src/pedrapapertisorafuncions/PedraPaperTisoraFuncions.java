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
            jugadaHumano = LibreriaFuncionesJuego.jugada();
            jugadaMaquina = LibreriaFuncionesJuego.jugadaOrdenador();

            LibreriaFuncionesJuego.impJugada("Has jugado ", jugadaHumano);
            LibreriaFuncionesJuego.impJugada("La maquina juega ", jugadaMaquina);

            quienGana = LibreriaFuncionesJuego.ganador(jugadaHumano, jugadaMaquina);

            LibreriaFuncionesJuego.impGanador(quienGana);
            if (quienGana==1) //huma
            {
                puntosHumano = LibreriaFuncionesJuego.aumentarMarcador(puntosHumano);
            }
            else if (quienGana==2) //huma
            {
                puntosMaquina = LibreriaFuncionesJuego.aumentarMarcador(puntosMaquina);
            }

            LibreriaFuncionesJuego.marcador(puntosHumano, puntosMaquina);
            
        }while(LibreriaFuncionesJuego.seguirJugando(puntosHumano, puntosMaquina));
        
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
    

    
    
}

