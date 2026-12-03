package com.example.conversor.model;

import org.springframework.stereotype.Component;

@Component
public class Fahrenheit extends UnidadTemperatura {

    public Fahrenheit() {
        super("Fahrenheit", "°F");
    }

    @Override
    public double aBase(double valor) {
        return (valor - 32) * 5.0 / 9.0;
    }

    @Override
    public double desdeBase(double valor) {
        return (valor * 9.0 / 5.0) + 32;
    }
}