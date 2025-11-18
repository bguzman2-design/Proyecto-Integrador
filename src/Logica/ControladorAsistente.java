/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

import BaseDatos.AsistenteTecnicoDao;
import java.util.List;

/**
 *
 * @author BRAYAN
 */
public class ControladorAsistente {
    private final AsistenteTecnicoDao asistenteDao = new AsistenteTecnicoDao();

    
    public String registrarAsistente(AsistenteTecnico asistente) {
    try {
        if (asistenteDao.existeAsistente(asistente.getNumeroTarjetaProfesional())) {
            return " Ya existe un tecnico registrado con esa tarjeta.";
        }else{
            asistenteDao.insertarTecnico(asistente);
            return "Asistente registrado correctamente.";
        }
    } catch (Exception e) {
        return "Error inesperado " + e.getMessage();
    }
}
    public AsistenteTecnico iniciarSesion(int numeroTarjeta, String clave) {
    AsistenteTecnico asistente = asistenteDao.obtenerAsistentePortarjeta(numeroTarjeta);
    
    if (asistente != null && (asistente.getClave().equals(clave) && asistente.getNumeroTarjetaProfesional()==numeroTarjeta)) {
        return asistente; 
    }
    return null; 
    }
    
    public void actualizarEstado(int tarjeta, String estado){
        asistenteDao.actualizarEstado(tarjeta, estado);
    }
    
    public boolean actualizarAsitente(AsistenteTecnico asistente) {
        if (asistente == null){
            return false;
        }
        return asistenteDao.actualizarAsistente(asistente);
    }
    
    public List<AsistenteTecnico> listarAsistentes() {
        return asistenteDao.obtenerAsistentes();
    }
    
    public List<AsistenteTecnico> listarAsistentesAprobados() {
        return asistenteDao.obtenerAsistentesAprobados();
    }
    
}
