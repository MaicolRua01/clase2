package com.ces2.clase2.repository;

import com.ces2.clase2.model.Vuelo;
import com.ces2.clase2.model.Escala;

import java.util.Arrays;
import java.util.List;

public class Class2Repository {

    public final static List<Vuelo> lista = Arrays.asList(

            new Vuelo("Brayan Rua", 301, "Avianca", 5500.500,
                    Arrays.asList(
                            new Escala("Bogotá", 4, "Miami"),
                            new Escala("Miami", 3, "New York")
                    )),

            new Vuelo("Yuly Andrea", 302, "LATAM", 4800.800,
                    Arrays.asList(
                            new Escala("Barranquilla", 5, "Panamá"),
                            new Escala("Panamá", 4, "México")
                    )),

            new Vuelo("Juan Casas", 303, "Copa Airlines", 6200.900,
                    Arrays.asList(
                            new Escala("Pereira", 3, "Lima"),
                            new Escala("Lima", 4, "Santiago"),
                            new Escala("Santiago", 3, "Buenos Aires")
                    )),

            new Vuelo("Luisa Uribe", 304, "American Airlines", 7100.300,
                    Arrays.asList(
                            new Escala("Bogotá", 4, "Dallas"),
                            new Escala("Dallas", 5, "Chicago")
                    )),

            new Vuelo("Luis Giraldo", 305, "Emirates", 15000.750,
                    Arrays.asList(
                            new Escala("Madrid", 3, "Dubái"),
                            new Escala("Dubái", 4, "Tokio")
                    )),

            new Vuelo("Juan Camilo", 306, "Qatar Airways", 13200.600,
                    Arrays.asList(
                            new Escala("Bogotá", 5, "Doha"),
                            new Escala("Doha", 3, "Estambul"),
                            new Escala("Estambul", 4, "Roma")
                    )),

            new Vuelo("Diego Sanchez", 307, "Iberia", 6400.200,
                    Arrays.asList(
                            new Escala("Medellín", 4, "Madrid"),
                            new Escala("Madrid", 3, "Barcelona")
                    )),

            new Vuelo("Carolina Silva", 308, "Air France", 7800.900,
                    Arrays.asList(
                            new Escala("Bogotá", 5, "París"),
                            new Escala("París", 4, "Berlín")
                    )),

            new Vuelo("Alexander Vargas", 309, "KLM", 8200.400,
                    Arrays.asList(
                            new Escala("Cali", 3, "Ámsterdam"),
                            new Escala("Ámsterdam", 4, "Bruselas"),
                            new Escala("Bruselas", 3, "Londres")
                    )),

            new Vuelo("Laura Mendoza", 310, "Turkish Airlines", 9100.650,
                    Arrays.asList(
                            new Escala("Bogotá", 4, "Estambul"),
                            new Escala("Estambul", 3, "Atenas")
                    )),

            new Vuelo("Roberto Álvarez", 311, "Lufthansa", 10500.000,
                    Arrays.asList(
                            new Escala("Bogotá", 4, "Frankfurt"),
                            new Escala("Frankfurt", 3, "Múnich"),
                            new Escala("Múnich", 40, "Zúrich")
                    ))
    );
}