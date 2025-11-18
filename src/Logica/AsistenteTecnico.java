/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

/**
 *
 * @author BRAYAN
 */
public class AsistenteTecnico extends Cliente{
    private int numeroTarjetaProfesional;

    public AsistenteTecnico(int numeroTarjetaProfesional,int nit, String nombre, String apellido, Long telefono, String correo, String clave, String direccion, String estado) {
        
        super(nit, nombre, apellido, telefono, correo, clave, direccion, estado);
        this.numeroTarjetaProfesional=numeroTarjetaProfesional;
        
    }
    
    //get y set de nit
    public int getNumeroTarjetaProfesional(){
        return this.numeroTarjetaProfesional;
    }
    public void setnumeroTarjetaProfesional(int numeroTarjetaProfesional){
        this.numeroTarjetaProfesional = numeroTarjetaProfesional;
    }
    
}
