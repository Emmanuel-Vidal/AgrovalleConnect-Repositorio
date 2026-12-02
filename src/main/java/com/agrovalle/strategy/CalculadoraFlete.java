package com.agrovalle.strategy;

public class CalculadoraFlete {

    private TarifaFleteStrategy strategy;

    public CalculadoraFlete(
            TarifaFleteStrategy strategy) {
        this.strategy = strategy;
    }

    public double calcular(double pesoKg) {
        return strategy.calcular(pesoKg);
    }
}