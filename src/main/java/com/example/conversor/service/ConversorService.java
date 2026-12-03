
package com.example.conversor.service;

import com.example.conversor.model.RegistroConversion;
import com.example.conversor.model.UnidadTemperatura;

import com.vaadin.flow.spring.annotation.VaadinSessionScope;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@VaadinSessionScope
public class ConversorService {

    private final List<UnidadTemperatura> unidades;
    private final List<RegistroConversion> historial;

    public ConversorService(List<UnidadTemperatura> unidades) {
        this.unidades = new ArrayList<>(unidades);
        this.historial = new ArrayList<>();
    }

    public RegistroConversion convertir(
            double valor,
            UnidadTemperatura origen,
            UnidadTemperatura destino) {

        if (!Double.isFinite(valor)) {
            throw new IllegalArgumentException(
                    "El valor debe ser un número válido."
            );
        }

        if (origen == null) {
            throw new IllegalArgumentException(
                    "Debes seleccionar una unidad de origen."
            );
        }

        if (destino == null) {
            throw new IllegalArgumentException(
                    "Debes seleccionar una unidad de destino."
            );
        }

        double resultado = origen.convertirA(destino, valor);

        RegistroConversion registro = new RegistroConversion(
                valor,
                origen,
                resultado,
                destino
        );

        historial.add(registro);

        return registro;
    }

    public Map<UnidadTemperatura, Double> convertirATodas(
            double valor,
            UnidadTemperatura origen) {

        if (!Double.isFinite(valor)) {
            throw new IllegalArgumentException(
                    "El valor debe ser un número válido."
            );
        }

        if (origen == null) {
            throw new IllegalArgumentException(
                    "Debes seleccionar una unidad de origen."
            );
        }

        Map<UnidadTemperatura, Double> resultados =
                new LinkedHashMap<>();

        for (UnidadTemperatura unidad : unidades) {

            double resultado = origen.convertirA(unidad, valor);

            resultados.put(unidad, resultado);
        }

        return Collections.unmodifiableMap(resultados);
    }

    public List<UnidadTemperatura> getUnidades() {
        return Collections.unmodifiableList(unidades);
    }

    public List<RegistroConversion> getHistorial() {
        return Collections.unmodifiableList(historial);
    }

    public void limpiarHistorial() {
        historial.clear();
    }
}