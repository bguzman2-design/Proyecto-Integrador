/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

import BaseDatos.AsistenteLugarDao;
import java.util.List;

/**
 *
 * @author BRAYAN
 */
public class ControladorAsistenteLugar {
    private final AsistenteLugarDao dao = new AsistenteLugarDao();

    public boolean asignarAsistenteALugar(int idLugar, int tarjetaAsistente) {
        return dao.asignarAsistenteALugar(idLugar, tarjetaAsistente);
    }
    
    public List<AsistenteTecnico> obtenerAsistentesPorLugar(int idLugar) {
        return dao.obtenerAsistentesPorLugar(idLugar);
    }
    public List<LugarDeProduccion> obtenerLugaresPorAsis(int tarjeta) {
        return dao.obtenerLugaresPorAsistente(tarjeta);
    }
}
