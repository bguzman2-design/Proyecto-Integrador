/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;
import BaseDatos.CultivoDao;
import java.util.List;

public class ControladorCultivo {

    public List<Cultivo> listarCultivos() {
        CultivoDao dao = new CultivoDao();
        return dao.obtenerCultivos();
    }
}
