/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;
/**
 *
 * @author BRAYAN
 */
public class Predio {
    int numeroPredial;
    private String nombre;
    private String direccion; //La del lugar de produccion
    private double coordenadas;
    private float area; //Suma del area de los lotes
    private int idLugarProduccion;
    private int nitoRutPropietario;
    
    public Predio(int numeroPredial, String nombre, String direccion, double coordenadas, float area, int idLugarProduccion,  int nitoRutPropietario){
        this.numeroPredial=numeroPredial;
        this.nombre=nombre;
        this.direccion=direccion;
        this.coordenadas=coordenadas;
        this.area=area;
        this.idLugarProduccion=idLugarProduccion;
        this.nitoRutPropietario=nitoRutPropietario;
    }
    
    //getters y setters
    public int getNumeroPredial(){
        return this.numeroPredial;
    }
    public void setNumeroPredial(int numeroPredial){
        this.numeroPredial=numeroPredial;
    }
    
    
    public String getNombre(){
        return this.nombre;
    }
    public void setNombre(String nombre){
        this.nombre=nombre;
    }
    
    
    public String getDireccion(){
        return this.direccion;
    }
    public void setDireccion(String direccion){
        this.direccion=direccion;
    }
    
    
    public double getCoordenadas(){
        return this.coordenadas;
    }
    public void setCoordenadas(double coordenadas){
        this.coordenadas=coordenadas;
    }
    
    
    public float getArea(){
        return this.area;
    }
    public void setArea(float area){
        this.area=area;
    }
    
    public int getLugar(){
        return this.idLugarProduccion;
    }
    public void setLugar(int idLugar){
        this.idLugarProduccion=idLugar;
    }
    
    public int getPropietario(){
        return this.nitoRutPropietario;
    }
    public void setPropietario(int nitPropietario){
        this.nitoRutPropietario=nitPropietario;
    }
    

}