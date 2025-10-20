package com.example.metalbandas.model;

public class ThrashMetalBand extends MetalBand { // 1 // HERENCIA

    // 4 // Encapsulamiento
    public ThrashMetalBand(String nombre) {
        super(nombre, "Thrash Metal");
    }

    // 3 // POLIMORFISMO
    @Override
    public String getInfo() {
        return super.getInfo() + " ¡El Thrash Metal es conocido por sus ritmos veloces y agresivos!";
    }
}