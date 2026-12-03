
package com.example.conversor.model;

public abstract class UnidadTemperatura implements Unidad, Convertible {

    private final String nombre;
    private final String simbolo;

    private static final double CERO_ABSOLUTO_C = -273.15;
    private static final double TOLERANCIA = 1e-9;

    protected UnidadTemperatura(String nombre, String simbolo) {
        this.nombre = nombre;
        this.simbolo = simbolo;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public String getSimbolo() {
        return simbolo;
    }

    public final double convertirA(UnidadTemperatura destino, double valor) {

        if (destino == null) {
            throw new IllegalArgumentException(
                "La unidad de destino no puede estar vacía."
            );
        }

        if (!Double.isFinite(valor)) {
            throw new IllegalArgumentException(
                "El valor debe ser un número válido y finito."
            );
        }

        double celsius = this.aBase(valor);

        if (!Double.isFinite(celsius)) {
            throw new IllegalArgumentException(
                "El resultado de la conversión no es válido."
            );
        }

        if (celsius < CERO_ABSOLUTO_C - TOLERANCIA) {
            throw new IllegalArgumentException(
                "Temperatura inferior al cero absoluto. "
                + "El valor mínimo permitido es "
                + String.format("%.2f", desdeBase(CERO_ABSOLUTO_C))
                + " " + simbolo + "."
            );
        }

        double resultado = destino.desdeBase(celsius);

        if (!Double.isFinite(resultado)) {
            throw new IllegalArgumentException(
                "El resultado de la conversión no es válido."
            );
        }

        return resultado;
    }

    @Override
    public String toString() {
        return getDescripcion();
    }
}
