package com.example.conversor.model;

import org.springframework.stereotype.Component;

@Component
public class Celsius extends UnidadTemperatura {

    public Celsius() {
        super("Celsius", "°C");
    }

    @Override
    public double aBase(double valor) {
        return valor;
    }

    @Override
    public double desdeBase(double valor) {
        return valor;
    }
}