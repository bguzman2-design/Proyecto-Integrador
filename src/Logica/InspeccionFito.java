/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;


/**
 *
 * @author BRAYAN
 */
import java.util.Date;

public class InspeccionFito {
    private int id;
    private String estadoFenologico;
    private int plantasInfestadas;
    private float porcentajeInfestacion;
    private int tarjetaAsistente;
    private int numeroLote;
    private Date fecha;

    // Constructor vacío

    // Constructor con todos los parámetros
    public InspeccionFito(int id, String estadoFenologico, int plantasInfestadas, float porcentajeInfestacion,
                          int tarjetaAsistente, int numeroLote, Date fecha) {
        this.id = id;
        this.estadoFenologico = estadoFenologico;
        this.plantasInfestadas = plantasInfestadas;
        this.porcentajeInfestacion = porcentajeInfestacion;
        this.tarjetaAsistente = tarjetaAsistente;
        this.numeroLote = numeroLote;
        this.fecha = fecha;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEstadoFenologico() {
        return estadoFenologico;
    }

    public void setEstadoFenologico(String estadoFenologico) {
        this.estadoFenologico = estadoFenologico;
    }

    public int getPlantasInfestadas() {
        return plantasInfestadas;
    }

    public void setPlantasInfestadas(int plantasInfestadas) {
        this.plantasInfestadas = plantasInfestadas;
    }

    public float getPorcentajeInfestacion() {
        return porcentajeInfestacion;
    }

    public void setPorcentajeInfestacion(float porcentajeInfestacion) {
        this.porcentajeInfestacion = porcentajeInfestacion;
    }

    public int getTarjetaAsistente() {
        return tarjetaAsistente;
    }

    public void setTarjetaAsistente(int tarjetaAsistente) {
        this.tarjetaAsistente = tarjetaAsistente;
    }

    public int getNumeroLote() {
        return numeroLote;
    }

    public void setNumeroLote(int numeroLote) {
        this.numeroLote = numeroLote;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }
}

