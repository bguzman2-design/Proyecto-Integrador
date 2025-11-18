/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

/**
 *
 * @author SALA-4
 */
public class Plaga {
    private int numero;
    private String nombre;
    private String especie;
    
    public Plaga(int numero, String nombre, String especie){
        this.numero=numero;
        this.nombre=nombre;
        this.especie=especie;
    }
    
    //setters y getters
    public void setNumero(int numero){
        this.numero=numero;
    }
    public int getNumero(){
        return this.numero;
    }
    
    
    public void setNombre(String nombre){
        this.nombre=nombre;
    }
    public String getNombre(){
        return this.nombre;
    }
    
    
    public void setEspecie(String especie){
        this.especie=especie;
    }
    public String getEspecie(){
        return this.especie;
    }
}
