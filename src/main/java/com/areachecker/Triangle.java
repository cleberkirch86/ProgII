package com.areachecker;

class Triangle implements Calculable {
    private final double base;
    private final double height;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    public double calcularArea() {
        return (base * height) / 2;
    }
}
