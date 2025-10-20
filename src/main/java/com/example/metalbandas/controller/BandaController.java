package com.example.metalbandas.controller;

import com.example.metalbandas.model.MetalBand;
import com.example.metalbandas.service.BandaService;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
public class BandaController {

    private final BandaService bandaService;

    public BandaController(BandaService bandaService) {
        this.bandaService = bandaService;
    }

    @GetMapping("/")
    public String inicio() {
        return "¡Bienvenido a la API de Bandas de Metal! Usa /banda?nombre=NOMBRE para buscar (GET) o /banda/add para registrar (POST).";
    }

    // MÉTODO GET
    @GetMapping("/banda")
    public String buscarSubgenero(@RequestParam(required = false) String nombre) {
        
        if (nombre == null || nombre.isEmpty()) {
            return "ERROR: Debes introducir una banda. Usa la URL así: /banda?nombre=NOMBRE";
        }
        
        MetalBand bandaEncontrada = bandaService.buscarBanda(nombre);
        return bandaEncontrada.getInfo();
    }

    // MÉTODO POST
    // 6 // Clase principal (Endpoint POST)
    // Ejemplo de uso con Postman: POST http://localhost:8080/banda/add
    @PostMapping("/banda/add")
    public String agregarBanda(
        @RequestParam String nombre,
        @RequestParam String subgenero) {
        
        // Llama al nuevo método del servicio para guardar la banda
        return bandaService.agregarBanda(nombre, subgenero);
    }
}