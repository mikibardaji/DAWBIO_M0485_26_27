/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Objectes;

/**
 *
 * @author mabardaji
 */
public class Ampolla {
    //Atributs especifics
    private  String material; 
    private int capacitatTotal;
    private String contingut;
    private boolean tap;
    private int dosificador;
    private int mlActual;
    
    
    public Ampolla()
    {
        //ampolles vidre i de 500 ml
        material = "Vidre";
        capacitatTotal = 1000;
        contingut = "";
        mlActual = 0;
        tap = false;
    }
    
    public Ampolla(int capacitatNovaMaquina, String materiaNovaMaquina)
    {
        material = materiaNovaMaquina;
        capacitatTotal = capacitatNovaMaquina;
        contingut = "";
        mlActual = 0;
        tap = false;
    }
    //metodes
    //static NO
    //canviar el valor
    public void setCapacitatTotal(int novaCapacitat)
    {
        capacitatTotal = novaCapacitat; //canvia el valor d'un atribut
    }
    
    public int getCapacitatTotal()
    {
        return capacitatTotal;
    }
    
    public void setmlActual(int nouml)
    {
       if (nouml> capacitatTotal)
        {
            mlActual = capacitatTotal;
        }
       else if(nouml<0)
       {
           mlActual = 0;
       }
       else
       {
           mlActual = nouml;
       }
        
    }
    
    public int getmlActual()
    {
        return mlActual;
    }

    public String getMaterial() {
        return material;
    }
    
    
}
