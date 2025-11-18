/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

public class InformeProductividad {

    private String nombreLugar;
    private int cantidadLotes;
    private int areaTotal;
    private int totalPlantas;
    private int capacidadTotalProduccion;

    public InformeProductividad(String nombreLugar, int cantidadLotes, int areaTotal, int totalPlantas, int capacidadTotalProduccion) {
        this.nombreLugar = nombreLugar;
        this.cantidadLotes = cantidadLotes;
        this.areaTotal = areaTotal;
        this.totalPlantas = totalPlantas;
        this.capacidadTotalProduccion = capacidadTotalProduccion;
    }

    public String getNombreLugar() { return nombreLugar; }
    public int getCantidadLotes() { return cantidadLotes; }
    public int getAreaTotal() { return areaTotal; }
    public int getTotalPlantas() { return totalPlantas; }
    public int getCapacidadTotalProduccion() { return capacidadTotalProduccion; }
}

