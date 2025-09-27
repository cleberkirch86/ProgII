package com.areachecker;

public class ShapeFactoryImpl {

    public Calculable createShape(ShapeType type, double... params) {
        switch (type) {
            case SQUARE:
                if (params.length != 1) throw new IllegalArgumentException("Quadrado requer 1 parâmetro: lado");
                return new Square(params[0]);
            case RECTANGLE:
                if (params.length != 2) throw new IllegalArgumentException("Retângulo requer 2 parâmetros: base, altura");
                return new Rectangle(params[0], params[1]);
            case CIRCLE:
                if (params.length != 1) throw new IllegalArgumentException("Círculo requer 1 parâmetro: raio");
                return new Circle(params[0]);
            case TRIANGLE:
                if (params.length != 2) throw new IllegalArgumentException("Triângulo requer 2 parâmetros: base, altura");
                return new Triangle(params[0], params[1]);
            case PARALLELOGRAM:
                if (params.length != 2) throw new IllegalArgumentException("Paralelogramo requer 2 parâmetros: base, altura");
                return new Parallelogram(params[0], params[1]);
            case TRAPEZOID:
                if (params.length != 3) throw new IllegalArgumentException("Trapézio requer 3 parâmetros: base maior, base menor, altura");
                return new Trapezoid(params[0], params[1], params[2]);
            case HEXAGON:
                if (params.length != 1) throw new IllegalArgumentException("Hexágono requer 1 parâmetro: lado");
                return new Hexagon(params[0]);
            case DIAMOND:
                if (params.length != 2) throw new IllegalArgumentException("Losango requer 2 parâmetros: diagonal maior, diagonal menor");
                return new Diamond(params[0], params[1]);
            case CUBE:
                if (params.length != 1) throw new IllegalArgumentException("Cubo requer 1 parâmetro: aresta");
                return new Cube(params[0]);
            default:
                throw new IllegalArgumentException("Tipo de forma desconhecido: " + type);
        }
    }
}
