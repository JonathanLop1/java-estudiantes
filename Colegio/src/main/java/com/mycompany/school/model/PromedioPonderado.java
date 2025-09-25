package com.school.model;

import java.util.List;

public class PromedioPonderado implements StrategyPromedio {
    @Override
    public double calcular(List<Double> notas) {
        double suma = 0;
        double peso = 1;
        for (double n : notas) {
            suma += n * peso++;
        }
        return (peso == 1) ? 0.0 : suma / (peso - 1);
    }
}
