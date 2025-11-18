/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Logica;
/**
 * @author BRAYAN
 */
public class ProyectoIntegrador {

    public static void main(String[] args) {
        ControladorProductor  controlador = new ControladorProductor();
        
        
         //Mostrar productores
        for (Productor p : controlador.listarProductores()){
            System.out.println("NIT: " + p.getNit()+ " Nombre: "+p.getNombre()+" "+p.getApellido());
        }
       
    }
}
