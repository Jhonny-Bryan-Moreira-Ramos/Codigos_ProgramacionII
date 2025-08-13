public class Main {
    public static void main(String[] args) {
        //Area: en cm y Perimetro: en cm
        FigurasGeometricas[] figuras = {
                new TrianguloRectangulo("Triangulo Rectangulo", 3, 4), // base, altura
                new Cuadrado ("Cuadrado", 50),//ladoComún
                new Rectangulo("Rectangulo", 80, 50),//base altura
                new TrianguloEscaleno("Triangulo Escaleno", 40, 40,50,50),//base altura, lado1, lado2
                new TrianguloIsosceles("Triangulo Isosceles", 50, 30, 50), // base, altura, lado común.
                new TrianguloEquilatero("Triangulo Equilatero", 50, 30), // base, altura, lado común.
                new Circulo("Circulo", 60),//radio
                new Cuadrado("Cuadrado",30)//lado común
        };

        for (FigurasGeometricas figura : figuras)
            System.out.println(figura);

    }
}