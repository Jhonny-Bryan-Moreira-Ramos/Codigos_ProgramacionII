public class Triangulo extends Figura {
    private double base;
    private double altura;

    public Triangulo(double base, double altura) {

        this.base = base;
        this.altura = altura;
    }

    public Triangulo(double triangulo) {


        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return (base * altura) / 2;
    }

    @Override
    public double calcularPerimetro() {
        // Supongamos que es un triángulo equilátero
        return 3 * base;
    }
}
