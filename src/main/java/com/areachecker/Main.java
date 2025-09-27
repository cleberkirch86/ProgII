package com.areachecker;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        ShapeFactoryImpl factory = new ShapeFactoryImpl();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Deseja executar os casos de teste prontos ou inserir os valores manualmente?");
        System.out.println("1. Casos de teste prontos");
        System.out.println("2. Inserir valores manualmente");
        System.out.print("Digite sua escolha: ");

        int escolha = scanner.nextInt();

        if (escolha == 1) {
            rodarTestesMesaProntos(factory);
        } else if (escolha == 2) {
            execucaoManual(factory, scanner);
        } else {
            System.out.println("Escolha inválida.");
        }

        scanner.close();
    }

    private static void rodarTestesMesaProntos(ShapeFactoryImpl factory) {
        System.out.println("\n--- Cenários de Teste do AreaChecker ---");

        try {
            // 1. Square
            Calculable square = factory.createShape(ShapeType.SQUARE, 5);
            System.out.println("Quadrado (lado: 5) -> Área: " + square.calcularArea());

            // 2. Rectangle
            Calculable rectangle = factory.createShape(ShapeType.RECTANGLE, 4, 6);
            System.out.println("Retângulo (base: 4, altura: 6) -> Área: " + rectangle.calcularArea());

            // 3. Circle
            Calculable circle = factory.createShape(ShapeType.CIRCLE, 3);
            System.out.println("Círculo (raio: 3) -> Área: " + circle.calcularArea());

            // 4. Triangle
            Calculable triangle = factory.createShape(ShapeType.TRIANGLE, 5, 8);
            System.out.println("Triângulo (base: 5, altura: 8) -> Área: " + triangle.calcularArea());

            // 5. Parallelogram
            Calculable parallelogram = factory.createShape(ShapeType.PARALLELOGRAM, 7, 4);
            System.out.println("Paralelogramo (base: 7, altura: 4) -> Área: " + parallelogram.calcularArea());

            // 6. Trapezoid
            Calculable trapezoid = factory.createShape(ShapeType.TRAPEZOID, 10, 6, 5);
            System.out.println("Trapézio (bases: 10, 6; altura: 5) -> Área: " + trapezoid.calcularArea());

            // 7. Hexagon
            Calculable hexagon = factory.createShape(ShapeType.HEXAGON, 4);
            System.out.println("Hexágono (lado: 4) -> Área: " + hexagon.calcularArea());

            // 8. Rhombus
            Calculable rhombus = factory.createShape(ShapeType.DIAMOND, 8, 6);
            System.out.println("Losango (diagonais: 8, 6) -> Área: " + rhombus.calcularArea());

            // 9. Cube (Surface Area)
            Calculable cube = factory.createShape(ShapeType.CUBE, 3);
            System.out.println("Cubo (aresta: 3) -> Área da Superfície: " + cube.calcularArea());

        } catch (IllegalArgumentException e) {
            System.err.println("Ocorreu um erro durante a criação da forma: " + e.getMessage());
        }

        System.out.println("\n--- Todos os testes foram concluídos. ---");
    }

    private static void execucaoManual(ShapeFactoryImpl factory, Scanner scanner) {
        while (true) {
            System.out.println("\n--- Verificador de Área ---");
            System.out.println("Selecione uma forma para calcular sua área:");
            System.out.println("1. Círculo");
            System.out.println("2. Retângulo");
            System.out.println("3. Quadrado");
            System.out.println("4. Triângulo");
            System.out.println("5. Paralelogramo");
            System.out.println("6. Losango");
            System.out.println("7. Trapézio");
            System.out.println("8. Hexágono");
            System.out.println("9. Cubo");
            System.out.println("0. Sair");
            System.out.print("Digite sua escolha: ");

            int esocolhaUsuario = scanner.nextInt();

            if (esocolhaUsuario == 0) {
                System.out.println("Saindo...");
                break;
            }

            ShapeType shapeType = null;
            double[] params = null;

            try {
                switch (esocolhaUsuario) {
                    case 1:
                        shapeType = ShapeType.CIRCLE;
                        System.out.print("Digite o raio do círculo: ");
                        params = new double[]{scanner.nextDouble()};
                        break;
                    case 2:
                        shapeType = ShapeType.RECTANGLE;
                        System.out.print("Digite a largura do retângulo: ");
                        double width = scanner.nextDouble();
                        System.out.print("Digite a altura do retângulo: ");
                        double height = scanner.nextDouble();
                        params = new double[]{width, height};
                        break;
                    case 3:
                        shapeType = ShapeType.SQUARE;
                        System.out.print("Digite o lado do quadrado: ");
                        params = new double[]{scanner.nextDouble()};
                        break;
                    case 4:
                        shapeType = ShapeType.TRIANGLE;
                        System.out.print("Digite a base do triângulo: ");
                        double base = scanner.nextDouble();
                        System.out.print("Digite a altura do triângulo: ");
                        height = scanner.nextDouble();
                        params = new double[]{base, height};
                        break;
                    case 5:
                        shapeType = ShapeType.PARALLELOGRAM;
                        System.out.print("Digite a base do paralelogramo: ");
                        base = scanner.nextDouble();
                        System.out.print("Digite a altura do paralelogramo: ");
                        height = scanner.nextDouble();
                        params = new double[]{base, height};
                        break;
                    case 6:
                        shapeType = ShapeType.DIAMOND;
                        System.out.print("Digite a primeira diagonal do losango: ");
                        double d1 = scanner.nextDouble();
                        System.out.print("Digite a segunda diagonal do losango: ");
                        double d2 = scanner.nextDouble();
                        params = new double[]{d1, d2};
                        break;
                    case 7:
                        shapeType = ShapeType.TRAPEZOID;
                        System.out.print("Digite a primeira base do trapézio: ");
                        double b1 = scanner.nextDouble();
                        System.out.print("Digite a segunda base do trapézio: ");
                        double b2 = scanner.nextDouble();
                        System.out.print("Digite a altura do trapézio: ");
                        height = scanner.nextDouble();
                        params = new double[]{b1, b2, height};
                        break;
                    case 8:
                        shapeType = ShapeType.HEXAGON;
                        System.out.print("Digite o lado do hexágono: ");
                        params = new double[]{scanner.nextDouble()};
                        break;
                    case 9:
                        shapeType = ShapeType.CUBE;
                        System.out.print("Digite o lado do cubo: ");
                        params = new double[]{scanner.nextDouble()};
                        break;
                    default:
                        System.out.println("Escolha inválida. Por favor, tente novamente.");
                        continue;
                }

                Calculable shape = factory.createShape(shapeType, params);
                System.out.println("A área do " + shapeType.toString().toLowerCase() + " é: " + shape.calcularArea());

            } catch (IllegalArgumentException e) {
                System.err.println("Erro: " + e.getMessage());
            } catch (Exception e) {
                System.err.println("Ocorreu um erro inesperado. Por favor, tente novamente.");
                scanner.next(); // Limpa o buffer do scanner
            }
        }
    }
}