package com.example.conversor.model;

import org.springframework.stereotype.Component;

@Component
public class Reaumur extends UnidadTemperatura {

    public Reaumur() {
        super("Réaumur", "°Ré");
    }

    @Override
    public double aBase(double valor) {
        return valor * 5.0 / 4.0;
    }

    @Override
    public double desdeBase(double valor) {
        return valor * 4.0 / 5.0;
    }
}