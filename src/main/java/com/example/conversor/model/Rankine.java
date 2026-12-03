package com.example.conversor.model;

import org.springframework.stereotype.Component;

@Component
public class Rankine extends UnidadTemperatura {

    public Rankine() {
        super("Rankine", "°R");
    }

    @Override
    public double aBase(double valor) {
        return (valor - 491.67) * 5.0 / 9.0;
    }

    @Override
    public double desdeBase(double valor) {
        return (valor * 9.0 / 5.0) + 491.67;
    }
}