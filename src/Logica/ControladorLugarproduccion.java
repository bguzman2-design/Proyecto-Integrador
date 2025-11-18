/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

import BaseDatos.LugarProduccionDao;
import java.util.List;
/**
 *
 * @author SALA-4
 */
public class ControladorLugarproduccion {
    private final LugarProduccionDao lugarDao = new LugarProduccionDao();
   
    public String registrarLugar(LugarDeProduccion lugar){
        try {
            // Verificar que el lugar no exista
            if (lugarDao.existeLugarProduccion(lugar.getId())) {
                return " Ya existe un lugar de producción con el ID " + lugar.getId();
            }

            //Insertar el lugar
            lugarDao.insertarLugarProduccion(lugar);
            return "Lugar de producción registrado exitosamente.";

        } catch (Exception e) {
            return "Error al registrar el lugar: " + e.getMessage();
        }
    }
    
    public void actualizarNombre (int id, String nuevoNombre){
        lugarDao.cambiarNombre(id, nuevoNombre);
    }
    
    public List<LugarDeProduccion> listarLugares(int nitorut){
        return lugarDao.obtenerLugares(nitorut);
    }
    
    public boolean tienePrediosAsociados(int idLugar) {
    return lugarDao.tienePrediosAsociados(idLugar);
    }

    public boolean eliminarLugar(int idLugar) {
        return lugarDao.eliminarLugar(idLugar);
    }
}


