package com.example.conversor.model;

import org.springframework.stereotype.Component;

@Component
public class Kelvin extends UnidadTemperatura {

    public Kelvin() {
        super("Kelvin", "K");
    }

    @Override
    public double aBase(double valor) {
        return valor - 273.15;
    }

    @Override
    public double desdeBase(double valor) {
        return valor + 273.15;
    }
}