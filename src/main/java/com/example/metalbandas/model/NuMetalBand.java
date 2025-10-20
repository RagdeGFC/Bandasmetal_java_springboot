package com.example.metalbandas.model;

public class NuMetalBand extends MetalBand { // 1 // HERENCIA (extiende la Clase Padre)

    // 4 // Encapsulamiento - Constructor que llama al padre
    public NuMetalBand(String nombre) {
        super(nombre, "Nu-Metal");
    }

    // 3 // POLIMORFISMO (Sobreescribimos el método getInfo)
    @Override
    public String getInfo() {
        // Llama al método del padre (super.getInfo()) y añade información polimórfica
        return super.getInfo() + " ¡El Nu-Metal se caracteriza por la fusión de metal, rap y rock alternativo!";
    }
}