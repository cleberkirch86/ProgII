package com.areachecker;

class Trapezoid implements Calculable {
    private final double largerBase;
    private final double smallerBase;
    private final double height;

    Trapezoid(double largerBase, double smallerBase, double height) {
        this.largerBase = largerBase;
        this.smallerBase = smallerBase;
        this.height = height;
    }

    @Override
    public double calcularArea() {
        return ((largerBase + smallerBase) * height) / 2;
    }
}
