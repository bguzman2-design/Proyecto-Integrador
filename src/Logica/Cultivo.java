/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;


/**
 *
 * @author SALA-4
 */
public class Cultivo {
    private int idCultivo;
    private String nombreComun;
    private String nombreCientifico;
    private String tipoCicloProduccion;

    public Cultivo(int idCultivo, String nombreComun, String nombreCientifico, String tipoCicloProduccion) {
        this.idCultivo = idCultivo;
        this.nombreComun = nombreComun;
        this.nombreCientifico = nombreCientifico;
        this.tipoCicloProduccion = tipoCicloProduccion;
    }

    public int getIdCultivo() {
        return idCultivo;
    }

    public String getNombreComun() {
        return nombreComun;
    }

    @Override
    public String toString() {
        return nombreComun; // así se mostrará en el JComboBox
    }
}