/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

import java.sql.Date;

public class InformeFitosanitarioDTO {

    private int numeroLote;
    private String especieVegetal;
    private double area;
    private int cantidadPlantas;
    private int idInspeccion;
    private String estadoFenologico;
    private String plaga;
    private int plantasInfectadas;
    private double porcentajeInfestacion;
    private Date fechaInspeccion;
    private String asistente;

    // Constructor completo
    public InformeFitosanitarioDTO(int numeroLote, String especieVegetal, double area, int cantidadPlantas,
                                   int idInspeccion, String estadoFenologico, String plaga,
                                   int plantasInfectadas, double porcentajeInfestacion,
                                   Date fechaInspeccion, String asistente) {

        this.numeroLote = numeroLote;
        this.especieVegetal = especieVegetal;
        this.area = area;
        this.cantidadPlantas = cantidadPlantas;
        this.idInspeccion = idInspeccion;
        this.estadoFenologico = estadoFenologico;
        this.plaga = plaga;
        this.plantasInfectadas = plantasInfectadas;
        this.porcentajeInfestacion = porcentajeInfestacion;
        this.fechaInspeccion = fechaInspeccion;
        this.asistente = asistente;
    }

    // -----------------------------
    // GETTERS Y SETTERS COMPLETOS
    // -----------------------------

    public int getNumeroLote() {
        return numeroLote;
    }

    public void setNumeroLote(int numeroLote) {
        this.numeroLote = numeroLote;
    }

    public String getEspecieVegetal() {
        return especieVegetal;
    }

    public void setEspecieVegetal(String especieVegetal) {
        this.especieVegetal = especieVegetal;
    }

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }

    public int getCantidadPlantas() {
        return cantidadPlantas;
    }

    public void setCantidadPlantas(int cantidadPlantas) {
        this.cantidadPlantas = cantidadPlantas;
    }

    public int getIdInspeccion() {
        return idInspeccion;
    }

    public void setIdInspeccion(int idInspeccion) {
        this.idInspeccion = idInspeccion;
    }

    public String getEstadoFenologico() {
        return estadoFenologico;
    }

    public void setEstadoFenologico(String estadoFenologico) {
        this.estadoFenologico = estadoFenologico;
    }

    public String getPlaga() {
        return plaga;
    }

    public void setPlaga(String plaga) {
        this.plaga = plaga;
    }

    public int getPlantasInfectadas() {
        return plantasInfectadas;
    }

    public void setPlantasInfectadas(int plantasInfectadas) {
        this.plantasInfectadas = plantasInfectadas;
    }

    public double getPorcentajeInfestacion() {
        return porcentajeInfestacion;
    }

    public void setPorcentajeInfestacion(double porcentajeInfestacion) {
        this.porcentajeInfestacion = porcentajeInfestacion;
    }

    public Date getFechaInspeccion() {
        return fechaInspeccion;
    }

    public void setFechaInspeccion(Date fechaInspeccion) {
        this.fechaInspeccion = fechaInspeccion;
    }

    public String getAsistente() {
        return asistente;
    }

    public void setAsistente(String asistente) {
        this.asistente = asistente;
    }
}

