/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package formularis;

import java.util.Scanner;

/**
 *
 * @author mabardaji
 */
public class Formularis {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String titol = "Formulari d'inscripcio";
        FormBuilder.mostrarTitol(titol);
        FormBuilder.validarCampAlfanumeric("Nom");
        FormBuilder.validarCampAlfanumeric("Cognom");
        FormBuilder.imprimirLinies(titol.length());
        FormBuilder.validarEmails("Posa el teu email");
    }
    
    
}
