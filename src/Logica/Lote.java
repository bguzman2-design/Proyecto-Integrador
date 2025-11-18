/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;
import java.util.Date;
/**
 *
 * @author BRAYAN
 */
public class Lote {
    private int numero;
    private int area;
    private Date fechaSiembra;
    private Date fechaEliminacion;
    private int capacidadProdu;
    private int idCultivo;
    private int cantPlantas;
    private int idLugarProduccion;
   
    
    public Lote(int numero, int area, Date fechaSiembra, Date fechaEliminacion,int capacidadProduccion, int idCultivo, int cantPlantas, int idLugarProduccion){
        this.numero=numero;
        this.area=area;
        this.fechaSiembra=fechaSiembra;
        this.fechaEliminacion=fechaEliminacion;
        this.capacidadProdu=capacidadProduccion;
        this.idCultivo=idCultivo;
        this.cantPlantas=cantPlantas;
        this.idLugarProduccion=idLugarProduccion;
    }
    
    //getters y setters
    public int getNumero(){
        return this.numero;
    }
    public void setnumero(int numero){
        this.numero = numero;
    }
    
    public int getArea(){
        return this.area;
    }
    public void setArea(int area){
        this.area = area;
    }
    
    public Date getFechaSiembra(){
        return this.fechaSiembra;
    }
    public void setFechaSiembra(Date fechaSiembra){
        this.fechaSiembra = fechaSiembra;
    } 
    
    public Date getFechaEliminacion(){
        return this.fechaEliminacion;
    }
    public void setFechaEliminacion(Date fechaEliminacion){
        this.fechaEliminacion = fechaEliminacion;
    }
    
    public int getCapacidadProduccion(){
        return this.area;
    }
    public void setCapacidadProduccion(int capacidadProduccion){
        this.capacidadProdu= capacidadProduccion;
    }
    
    public int getIdCultivo(){
        return this.idCultivo;
    }
    public void setIdCultivo(int idCultivo){
        this.idCultivo = idCultivo;
    }
  
    public int getCantPlantas(){
        return this.cantPlantas;
    }
    public void setCantPlantas(int cantPlantas){
        this.cantPlantas = cantPlantas;
    }
    
    public int getIdLugar(){
        return this.idLugarProduccion;
    }
    public void setIdLugar(int idLugarProduccion){
        this.idLugarProduccion = idLugarProduccion;
    }
}
