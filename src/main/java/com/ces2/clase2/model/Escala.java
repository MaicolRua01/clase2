package com.ces2.clase2.model;

public class Escala {

    private String ciudad;
    private int numVuelos;
    private String destino;

    public Escala(String ciudad, int numVuelos, String destino) {
        this.ciudad = ciudad;
        this.numVuelos = numVuelos;
        this.destino = destino;
    }

    // Getters
    public String getCiudad() { return ciudad; }
    public int getNumVuelos() { return numVuelos; }
    public String getDestino() { return destino; }

    // Setters
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }
    public void setNumVuelos(int numVuelos) { this.numVuelos = numVuelos; }
    public void setDestino(String destino) { this.destino = destino; }
}