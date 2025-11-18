/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

import BaseDatos.InspeccionFitoDao;
import BaseDatos.LoteDao;
import java.util.Date;
import java.util.List;

public class ControladorInspeccionFito {

    private final InspeccionFitoDao dao = new InspeccionFitoDao();
    private final LoteDao loteDao = new LoteDao();

    public boolean registrarInspeccion(String estadoFenologico, int plantasInfestadas,
                                       int tarjetaAsistente, int numeroLote, Date fecha) {
        // Obtener el lote
        Lote lote = loteDao.obtenerLotePorNumero(numeroLote);
        if (lote == null) {
            System.err.println("❌ Error: No existe el lote con número " + numeroLote);
            return false;
        }
        // Validar cantidad de plantas infestadas
        if (plantasInfestadas > lote.getCantPlantas()) {
            System.err.println("Error: Las plantas infestadas no pueden ser mayores que las del lote.");
            return false;
        }
        // Calcular porcentaje
        float porcentaje = ((float) plantasInfestadas / lote.getCantPlantas()) * 100;

        InspeccionFito inspeccion = new InspeccionFito(
                0,
                estadoFenologico,
                plantasInfestadas,
                porcentaje,
                tarjetaAsistente,
                numeroLote,
                fecha
        );
        return dao.insertarInspeccion(inspeccion);
    }
    
    public List<InspeccionFito> obtenerInspeccionesDeLote(int numeroLote) {
        return dao.listarInspeccionesPorLote(numeroLote);
    }
}

