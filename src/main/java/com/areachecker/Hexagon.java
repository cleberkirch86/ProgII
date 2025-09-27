package com.areachecker;

class Hexagon implements Calculable {
    private final double side;

    Hexagon(double side) {
        this.side = side;
    }

    @Override
    public double calcularArea() {
        return (3 * Math.sqrt(3) * side * side) / 2;
    }
}
