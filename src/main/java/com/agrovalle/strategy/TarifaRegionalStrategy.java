package com.agrovalle.strategy;

public class TarifaRegionalStrategy
        implements TarifaFleteStrategy {

    @Override
    public double calcular(double pesoKg) {
        return pesoKg * 1000;
    }
}