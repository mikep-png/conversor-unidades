
package com.example.conversor.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class RegistroConversion {

    private final double valorOriginal;
    private final UnidadTemperatura unidadOrigen;
    private final double valorConvertido;
    private final UnidadTemperatura unidadDestino;
    private final LocalDateTime fechaHora;

    public RegistroConversion(
            double valorOriginal,
            UnidadTemperatura unidadOrigen,
            double valorConvertido,
            UnidadTemperatura unidadDestino) {

        this.valorOriginal = valorOriginal;
        this.unidadOrigen = unidadOrigen;
        this.valorConvertido = valorConvertido;
        this.unidadDestino = unidadDestino;
        this.fechaHora = LocalDateTime.now();
    }

    public double getValorOriginal() {
        return valorOriginal;
    }

    public UnidadTemperatura getUnidadOrigen() {
        return unidadOrigen;
    }

    public double getValorConvertido() {
        return valorConvertido;
    }

    public UnidadTemperatura getUnidadDestino() {
        return unidadDestino;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public String getFechaHoraFormateada() {
        DateTimeFormatter formato =
                DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        return fechaHora.format(formato);
    }

    public String getDescripcion() {
        return String.format(
                "%.2f %s = %.2f %s",
                valorOriginal,
                unidadOrigen.getSimbolo(),
                valorConvertido,
                unidadDestino.getSimbolo()
        );
    }

    @Override
    public String toString() {
        return getFechaHoraFormateada() + " | " + getDescripcion();
    }
}