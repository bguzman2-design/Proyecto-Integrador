/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

import BaseDatos.PropietarioDao;
import java.util.List;

/**
 *
 * @author BRAYAN
 */
public class ControladorPropietario {
    private final PropietarioDao propietarioDao = new PropietarioDao();

    
    public String registrarPropietario(Propietario propietario) {
    try {
        if (propietarioDao.existePropietario(propietario.getNit())) {
            return " Ya existe un propietario registrado con ese NIT.";
        }else{
            propietarioDao.insertarPropietario(propietario);
            return "Propietario registrado correctamente.";
        }
    } catch (Exception e) {
        return "Error inesperado " + e.getMessage();
    }
}
    
    public Propietario iniciarSesion(int nit, String clave) {
    Propietario propietario = propietarioDao.obtenerPropietarioPorNIT(nit);
    
    if (propietario != null && (propietario.getClave().equals(clave) && propietario.getNit()==nit)) {
        return propietario; 
    }
    return null; 
    }
    
    public boolean actualizarPropietario(Propietario propietario) {
        if (propietario == null){
            return false;
        }
        return propietarioDao.actualizarPropietario(propietario);
    }
    public void actualizarEstado(int nit, String estado){
        propietarioDao.actualizarEstado(nit, estado);
    }
    
    public List<Propietario> listarPropietarios() {
        
        return propietarioDao.obtenerPropietarios();
        
    }
}
