package com.ces2.clase2.controller;

import com.ces2.clase2.model.Vuelo;
import com.ces2.clase2.model.Escala;
import com.ces2.clase2.repository.Class2Repository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Controller
public class Class2Controller {

    @GetMapping({"/", "/index"})
    public String index(Model model) {
        model.addAttribute("title", "Sistema de vuelos");
        model.addAttribute("message", "Menú de consultas aéreas ✈️");
        return "index";
    }


    @GetMapping("/peticion1")
    public String peticion1(Model model) {

        String salida = Class2Repository.lista.stream()
                .map(Vuelo::getPiloto)
                .collect(Collectors.joining(", "));

        model.addAttribute("resultado", salida);
        return "view1";
    }


    @GetMapping("/peticion2")
    public String peticion2(Model model) {

        DoubleSummaryStatistics estadisticas = Class2Repository.lista.stream()
                .collect(Collectors.summarizingDouble(vuelo -> vuelo.getEscalas().size()));

        model.addAttribute("conteo", estadisticas.getCount());
        model.addAttribute("sumatotal", estadisticas.getSum());
        model.addAttribute("promedio", estadisticas.getAverage());
        model.addAttribute("min", estadisticas.getMin());
        model.addAttribute("max", estadisticas.getMax());

        return "view2";
    }


    @GetMapping("/peticion3")
    public String peticion3(Model model) {

        List<Escala> escalas = Class2Repository.lista.stream()
                .flatMap(vuelo -> vuelo.getEscalas().stream())
                .toList();

        List<String> nombres = escalas.stream()
                .map(Escala::getCiudad)
                .toList();

        model.addAttribute("escalas", escalas);
        model.addAttribute("nombres", nombres);

        return "view3";
    }


    @GetMapping("/peticion4")
    public String peticion4(Model model) {

        Boolean sinEscalas = Class2Repository.lista.stream()
                .anyMatch(vuelo -> vuelo.getEscalas().isEmpty());

        Boolean masDeUnaEscala = Class2Repository.lista.stream()
                .anyMatch(vuelo -> vuelo.getEscalas().size() > 1);

        Boolean noMasDeDos = Class2Repository.lista.stream()
                .noneMatch(vuelo -> vuelo.getEscalas().size() >= 2);

        model.addAttribute("sinEscalas", sinEscalas);
        model.addAttribute("masDeUnaEscala", masDeUnaEscala);
        model.addAttribute("noMasDeDos", noMasDeDos);

        return "view4";
    }


    @GetMapping("/peticion5")
    public String peticion5(Model model) {

        List<Escala> escalas = Class2Repository.lista.stream()
                .flatMap(vuelo -> vuelo.getEscalas().stream())
                .toList();

        Optional<Escala> mayor = escalas.stream()
                .max(Comparator.comparing(Escala::getNumVuelos));

        mayor.ifPresent(e -> model.addAttribute("mayorEscala", e));

        return "view5";
    }
}