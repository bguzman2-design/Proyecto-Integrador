/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

import BaseDatos.LoteDao;
import java.util.List;

/**
 *
 * @author BRAYAN
 */
public class ControladorLote {
    private final LoteDao dao = new LoteDao();
    
    public boolean registrarLote(Lote lote) {
    boolean insertado = dao.insertarLote(lote);

    if (insertado) {
        System.out.println("✅ Lote registrado correctamente.");
    } else {
        System.out.println("❌ No se pudo registrar el lote.");
    }
    return insertado;
}
    public boolean eliminarLote(int numeroLote) {
        boolean eliminado = dao.eliminarLote(numeroLote);
        if (eliminado) {
            System.out.println("✅ Lote eliminado correctamente (lógicamente).");
        } else {
            System.out.println("❌ No se pudo eliminar el lote o ya estaba eliminado.");
        }
        return eliminado;
    }
    
    public boolean cambiarCantidadLote(int numeroLote, int nuevaCantidad) {
        boolean editado = dao.editarCantidadLote(numeroLote, nuevaCantidad);
        if (editado) {
            System.out.println("✅ La cantidad del lote "+numeroLote+" a sido editada");
        } else {
            System.out.println("❌ La cantidad del lote "+numeroLote+" no se ha podido editar");
        }
        return editado;
    }
    
    public boolean cambiarCapacidadProdu(int numeroLote, int nuevaCapacidad) {
        boolean editado = dao.editarCapacidadLote(numeroLote, nuevaCapacidad);
        if (editado) {
            System.out.println("✅ La capacidad del lote "+numeroLote+" a sido editada");
        } else {
            System.out.println("❌ La capacidad del lote "+numeroLote+" no se a podido editar");
        }
        return editado;
    }
    
    public List<Lote> listarLotes(int idLugar){
        return dao.obtenerLotes(idLugar);
    }

}
