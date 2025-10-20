package com.example.metalbandas.service;

import com.example.metalbandas.model.MetalBand;
import com.example.metalbandas.model.NuMetalBand;
import com.example.metalbandas.model.ThrashMetalBand;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class BandaService {

    private final Map<String, String> bandSubgenreMap = new HashMap<>();

    public BandaService() {
        bandSubgenreMap.put("korn", "Nu-Metal");
        bandSubgenreMap.put("limp bizkit", "Nu-Metal");
        bandSubgenreMap.put("slipknot", "Nu-Metal");
        bandSubgenreMap.put("metallica", "Thrash Metal");
        bandSubgenreMap.put("slayer", "Thrash Metal");
        bandSubgenreMap.put("megadeth", "Thrash Metal");
        bandSubgenreMap.put("anthrax", "Thrash Metal");
        bandSubgenreMap.put("death", "Death Metal");
        bandSubgenreMap.put("pantera", "Groove Metal");
    }

    // Método GET para ver informacion de una banda
    public MetalBand buscarBanda(String nombreBanda) {
        // Lógica de búsqueda...
        String subgenre = bandSubgenreMap.get(nombreBanda.toLowerCase());

        if (subgenre == null) {
            return new MetalBand(nombreBanda, "No registrado"); 
        }

        switch (subgenre) {
            case "Nu-Metal":
                return new NuMetalBand(nombreBanda);
            case "Thrash Metal":
                return new ThrashMetalBand(nombreBanda);
            default:
                return new MetalBand(nombreBanda, subgenre);
        }
    }

    // Método POST para añadir una nueva banda
    public String agregarBanda(String nombre, String subgenero) {
        String nombreLimpio = nombre.toLowerCase();

        if (bandSubgenreMap.containsKey(nombreLimpio)) {
            return "La banda '" + nombre + "' ya está registrada como " + bandSubgenreMap.get(nombreLimpio) + ".";
        }
        
        // 5 // Encapsulamiento de datos: Guardamos la nueva banda.
        bandSubgenreMap.put(nombreLimpio, subgenero);
        return "¡Banda '" + nombre + "' registrada exitosamente como " + subgenero + "!";
    }
}