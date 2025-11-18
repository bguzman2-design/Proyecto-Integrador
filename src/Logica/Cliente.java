/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

/**
 *
 * @author BRAYAN
 */
public abstract class Cliente {
    
    private int nit;
    private String nombre;
    private String apellido;
    private String direccion;
    private Long telefono;
    private String correo;
    private String clave;
    private String estado;
    
    public Cliente(int nit, String nombre, String apellido, Long telefono, String correo, String clave, String direccion,  String estado){
        this.nit = nit;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono=telefono;
        this.correo=correo;
        this.clave=clave;
        this.direccion = direccion;
        this.estado = estado;
    }
    
    //get y set de nit
    public int getNit(){
        return this.nit;
    }
    public void setNit(int nit){
        this.nit = nit;
    }
    
    //get y set de nombre
    public String getNombre(){
        return this.nombre;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    
    //get y set de apellido
    public String getApellido(){
        return this.apellido;
    }
    public void setApellido(String apellido){
        this.apellido = apellido;
    }
    
    //get y set de direccion
    public String getDireccion(){
        return this.direccion;
    }
    public void setDireccion(String direccion){
        this.direccion = direccion;
    }
    
    //get y set de telefono
    public long getTelefono(){
        return this.telefono;
    }
    public void setTelefono(long telefono){
        this.telefono = telefono;
    }
    
    //get y set de correo
    public String getCorreo(){
        return this.correo;
    }
    public void setCorreo(String correo){
        this.correo = correo;
    }
    
    //get y set de contraseña
    public String getClave(){
        return this.clave;
    }
    public void setClave(String clave){
        this.clave = clave;
    }
    
    //get y set de contraseña
    public String getEstado(){
        return this.estado;
    }
    public void setEStado(String estado){
        this.estado = estado;
    }
    
}
