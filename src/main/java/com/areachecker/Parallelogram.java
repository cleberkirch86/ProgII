package com.areachecker;

class Parallelogram implements Calculable {
    private final double base;
    private final double height;

    Parallelogram(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    public double calcularArea() {
        return base * height;
    }
}
