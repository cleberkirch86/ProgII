package com.areachecker;

class Diamond implements Calculable {
    private final double largerDiagonal;
    private final double smallerDiagonal;

    Diamond(double largerDiagonal, double smallerDiagonal) {
        this.largerDiagonal = largerDiagonal;
        this.smallerDiagonal = smallerDiagonal;
    }

    @Override
    public double calcularArea() {
        return (largerDiagonal * smallerDiagonal) / 2;
    }
}
