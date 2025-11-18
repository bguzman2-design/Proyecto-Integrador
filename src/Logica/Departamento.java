/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

/**
 *
 * @author BRAYAN
 */
public class Departamento {
    private String id;
    private String nombre;
    
    public Departamento(String id, String nombre){
        this.id=id;
        this.nombre=nombre;
    }
    
    //Setters y getters
    public void setId(String id){
        this.id=id;
    }
    public String getId(){
        return this.id;
    }
    
    public void setNombre(String nombre){
        this.nombre=nombre;
    }
    public String getNombre(){
        return this.nombre;
    }
    
    
}
