/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package concurso;

/**
 *
 * @author mabardaji
 */
public class Concurso {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String respuesta;
        int puntsAcum=0, puntPregunta;
        //declaro lo que haga
        
        //recoger string PreguntaThor.PrimeraPregunta();
        respuesta = PreguntaThor.PrimeraPregunta();
        //ir al verificador
        puntPregunta = PreguntaThor.respostaPrimera(respuesta);
//        System.out.println("pregunta 1 " + puntPregunta );
        puntsAcum += puntPregunta;
        
        
        respuesta = DylanPreguntes.PrimeraPregunta();
        puntPregunta = DylanPreguntes.respostaPrimera(respuesta);
 //       System.out.println("pregunta 2 " + puntPregunta );
        puntsAcum += puntPregunta;
        System.out.println("Llevas  " + puntsAcum + " puntos") ;
                
    }
    
}
