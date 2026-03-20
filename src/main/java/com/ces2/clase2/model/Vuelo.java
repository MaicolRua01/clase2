package com.ces2.clase2.model;

import java.util.List;

public class Vuelo {

    private String piloto;
    private int num_vuelo;
    private String aerolinea;
    private Double recaudado;
    private List<Escala> escalas;

    public Vuelo(String piloto, int num_vuelo, String aerolinea, Double recaudado, List<Escala> escalas) {
        this.piloto = piloto;
        this.num_vuelo = num_vuelo;
        this.aerolinea = aerolinea;
        this.recaudado = recaudado;
        this.escalas = escalas;
    }

    // Getters
    public String getPiloto() { return piloto; }
    public int getNum_vuelo() { return num_vuelo; }
    public String getAerolinea() { return aerolinea; }
    public Double getRecaudado() { return recaudado; }
    public List<Escala> getEscalas() { return escalas; }

    // Setters
    public void setPiloto(String piloto) { this.piloto = piloto; }
    public void setNum_vuelo(int num_vuelo) { this.num_vuelo = num_vuelo; }
    public void setAerolinea(String aerolinea) { this.aerolinea = aerolinea; }
    public void setRecaudado(Double recaudado) { this.recaudado = recaudado; }
    public void setEscalas(List<Escala> escalas) { this.escalas = escalas; }
}