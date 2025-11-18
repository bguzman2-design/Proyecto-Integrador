/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

/**
 *
 * @author BRAYAN
 */
public class Municipio {
    private String id;
    private String nombre;
    private String idDepartamento;
    
    public Municipio(String id, String nombre, String idDepartamento){
        this.id=id;
        this.nombre=nombre;
        this.idDepartamento=idDepartamento;
    }
    
    //getters y setters
    public String getId(){
        return this.id;
    }
    public void setId(String id){
        this.id = id;
    }
    
    
    public String getNombre(){
        return this.nombre;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    
    
    public String getIdDepartamento(){
        return this.idDepartamento;
    }
    public void setIdDepartamento(String idDepartamento){
        this.idDepartamento = idDepartamento;
    }
}
