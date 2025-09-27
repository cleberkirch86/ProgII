package com.areachecker;

class Circle implements Calculable {
    private final double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double calcularArea() {
        return Math.PI * radius * radius;
    }
}
