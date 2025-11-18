/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;


public class InfestacionTrimestralDTO {

    private String nombreCultivo;
    private int cantidadLotes;
    private int totalPlantas;
    private int plantasInfestadas;
    private float porcentajeInfestacion;

    public InfestacionTrimestralDTO(String nombreCultivo, int cantidadLotes, int totalPlantas,
                                    int plantasInfestadas, float porcentajeInfestacion) {
        this.nombreCultivo = nombreCultivo;
        this.cantidadLotes = cantidadLotes;
        this.totalPlantas = totalPlantas;
        this.plantasInfestadas = plantasInfestadas;
        this.porcentajeInfestacion = porcentajeInfestacion;
    }

    public String getNombreCultivo() { return nombreCultivo; }
    public int getCantidadLotes() { return cantidadLotes; }
    public int getTotalPlantas() { return totalPlantas; }
    public int getPlantasInfestadas() { return plantasInfestadas; }
    public float getPorcentajeInfestacion() { return porcentajeInfestacion; }
}

