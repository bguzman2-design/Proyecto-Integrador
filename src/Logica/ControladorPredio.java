/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

import BaseDatos.PredioDAO;
import BaseDatos.LugarProduccionDao;
import java.util.List;

public class ControladorPredio {

    private final PredioDAO predioDao;
    private final LugarProduccionDao lugarDao;

    public ControladorPredio() {
        predioDao = new PredioDAO();
        lugarDao = new LugarProduccionDao();
    }

    public String registrarPredio(Predio predio) {
        // 1️⃣ Verificar si el lugar de producción existe
        if (!lugarDao.existeLugarProduccion(predio.getLugar())) {
            return "El lugar de producción con ID " + predio.getLugar() + " no existe.";
        }

        // 2️⃣ Verificar si ya existe el predio
        if (predioDao.existePredio(predio.getNumeroPredial())) {
            return " El predio con número " + predio.getNumeroPredial() + " ya existe en la base de datos."; 
        }

        // 3️⃣ Si pasa las validaciones, insertar
        predioDao.insertarPredio(predio);
        return "Predio registrado correctamente.";
    }
    public List<Predio> listarPredios(int nitPropietario){
        return predioDao.obtenerPredios(nitPropietario);
    }
    


    public boolean eliminarPredio(int numeroPredial) {
        return predioDao.eliminarpredio(numeroPredial);
    }
    
    public void actualizarNombre (int numeroPredial, String nuevoNombre){
        predioDao.cambiarNombre(numeroPredial, nuevoNombre);
    }
}


