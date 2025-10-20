package com.example.metalbandas.model;

// 1 // Importando librerias necesarias

public class MetalBand { // 2 // Nombre de la clase principal (PadreObjeto)
    
    // 3 // Declaración de atributos/variables
    private String nombre;
    private String subgenero;
    
    // 4 // Encapsulamiento (variables protegidas y controladas)
    // Constructor
    public MetalBand(String nombre, String subgenero) {
        this.nombre = nombre;
        this.subgenero = subgenero;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public String getSubgenero() {
        return subgenero;
    }

    // 6 // Clase principal (siempre se usa el método saludo)
    // Este método usa los atributos del padre y será sobrescrito.
    public String getInfo() {
        return "Banda: " + this.nombre + ". Subgénero general: " + this.subgenero + ".";
    }
}