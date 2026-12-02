package com.agrovalle.strategy;

public class TarifaLocalStrategy
        implements TarifaFleteStrategy {

    @Override
    public double calcular(double pesoKg) {
        return pesoKg * 500;
    }
}