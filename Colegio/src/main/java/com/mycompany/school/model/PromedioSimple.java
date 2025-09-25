package com.school.model;

import java.util.List;

public class PromedioSimple implements StrategyPromedio {
    @Override
    public double calcular(List<Double> notas) {
        return notas.stream().mapToDouble(d -> d).average().orElse(0.0);
    }
}
