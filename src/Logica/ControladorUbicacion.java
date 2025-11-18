/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

import BaseDatos.DepartamentoDAO;
import BaseDatos.MunicipioDAO;
import Vistas.VistaProductor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class ControladorUbicacion {
    private final VistaProductor vista;
    private final DepartamentoDAO departamentoDAO;
    private final MunicipioDAO municipioDAO;

    public ControladorUbicacion(VistaProductor vista) {
        this.vista = vista;
        this.departamentoDAO = new DepartamentoDAO();
        this.municipioDAO = new MunicipioDAO();
    }
/**
    private void inicializar() {
        cargarDepartamentos();

        vista.getDepartamentos().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String depSeleccionado = (String) vista.getDepartamentos().getSelectedItem();
                if (depSeleccionado != null) {
                    int idDepartamento = departamentoDAO.obtenerIdDepartamentoPorNombre(depSeleccionado);
                    cargarMunicipios(idDepartamento);
                }
            }
        });
    }

    private void cargarDepartamentos() {
        vista.getDepartamentos().removeAllItems();
        List<String> departamentos = departamentoDAO.listarDepartamentos();
        for (String dep : departamentos) {
            vista.getDepartamentos().addItem(dep);
        }
    }

    private void cargarMunicipios(int idDepartamento) {
        vista.getMunicipios().removeAllItems();
        List<String> municipios = municipioDAO.listarMunicipiosPorDepartamento(idDepartamento);
        for (String muni : municipios) {
            vista.getMunicipios().addItem(muni);
        }
    }**/
}




