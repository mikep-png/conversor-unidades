package com.example.conversor.model;

public interface Unidad {

    String getNombre();

    String getSimbolo();

    default String getDescripcion() {
        return getNombre() + " (" + getSimbolo() + ")";
    }
}