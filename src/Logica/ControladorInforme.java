/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

import BaseDatos.InformeDao;
import java.util.List;

public class ControladorInforme {

    private final InformeDao dao;

    public ControladorInforme() {
        dao = new InformeDao();
    }

    public List<InformeProductividad> obtenerInforme(String municipio) {
        return dao.obtenerInformeProductividad(municipio);
    }
    public List<InfestacionTrimestralDTO> obtenerInfestacionTrimestral() {
        return dao.listarInfestacionTrimestral();
    }
    
    public List<InformeFitosanitarioDTO> obtenerInformeFitosanitario(int lote) {
    return dao.obtenerInformeFitosanitario(lote);
    }

}
