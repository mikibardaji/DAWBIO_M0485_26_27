/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Objectes;

/**
 *
 * @author mabardaji
 */
public class Punto {
    private int x;
    private int y;
    
//    public Punto()
//    {
//        this.x = 1;
//        this.y = 0;
//    }
    public Punto(int x, int y)
    {
        this.x = x;
        this.y = y;
    }
    
    public int getX()
    {
        return x;
    }
    
    public int getY()
    {
        return this.y;
    }
    public void setX(int x)
    {
        this.x = x;
    }
    
    public void setY(int y)
    {
        this.y = y;
    }
    
    public void imprime()
    {
        System.out.println("(" + getX() + "," + getY() + ")");
    }
    
    public void setXY(int x, int y)
    {
        this.x = x;
        this.y = y;
    }
    
    // Desplaza el punto la cantidad (dx,dy) indicada.
//Ejemplo: Si el punto (1,1) se desplaza (2,5) entonces estará en (3,6)
    public void desplaza(int dx, int dy)
    {
        this.x += dx;
        this.y += dy;
    }
    
     public double distancia(Punto p) 
     {
         int restaX = this.getX() - p.getX();
         int restaY = this.getY() - p.getY();
         int restaXCuadrado = restaX * restaX;
         int restaYCuadrado = restaY * restaY;
         int suma = restaXCuadrado + restaYCuadrado;
         return Math.sqrt(suma);
         
     }
}
