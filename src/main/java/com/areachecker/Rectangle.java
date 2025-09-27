package com.areachecker;

class Rectangle implements Calculable {
    private final double base;
    private final double height;

    Rectangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    public double calcularArea() {
        return base * height;
    }
}
