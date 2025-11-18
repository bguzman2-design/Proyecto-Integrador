/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

/**
 *
 * @author BRAYAN
 */
public class LugarDeProduccion {
    private int id;
    private String nombre;
    private int idMunicipio;
    private String nombreDepartamento;
    private String nombreMunicipio;
    private int nitProductor;
    

    public LugarDeProduccion(int id, String nombre, int idMunicipio, String nombreDepartamento, String nombreMunicipio, int nitProductor){
        this.id=id;
        this.nombre=nombre;
        this.idMunicipio=idMunicipio;
        this.nitProductor=nitProductor;
        this.nombreDepartamento=nombreDepartamento;
        this.nombreMunicipio=nombreMunicipio;
    }
    
    //Setter y getters
    public void setId(int id) {
        this.id = id;
    }
    public int getId() {
        return this.id;
    }
    
    // nombre get y set
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getNombre() {
        return this.nombre;
    }
    
    //id municipio get y set
    public void setidMunicipio(int idMunicipio) {
        this.idMunicipio = idMunicipio;
    }
    public int getidMunicipio() {
        return this.idMunicipio;
    }
    
    // id produdctor get y set
    public void setNitproductor(int nitProductor) {
        this.nitProductor = nitProductor;
    }
    public int getNitproductor() {
        return this.nitProductor;
    }
    
    // get y set nombre del municipio
    public String getNombreMunicipio() {
        return nombreMunicipio;
    }
    public void setNombreMunicipio(String nombreMunicipio) {
        this.nombreMunicipio = nombreMunicipio;
    }

    //get y set nombre del departamento
    public String getNombreDepartamento() {
        return nombreDepartamento;
    }
    public void setNombreDepartamento(String nombreDepartamento) {
        this.nombreDepartamento = nombreDepartamento;
    }
    @Override
public String toString() {
    return nombre; // mostrará el nombre del lugar en el JComboBox
}

    
    
}
