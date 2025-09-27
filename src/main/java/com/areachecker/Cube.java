package com.areachecker;

class Cube implements Calculable {
    private final double edge;

    Cube(double edge) {
        this.edge = edge;
    }

    @Override
    public double calcularArea() {
        // Calculating total surface area
        return 6 * edge * edge;
    }
}
