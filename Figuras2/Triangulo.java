public abstract class Triangulo extends FigurasGeometricas{
    protected final String figura1;
    protected double base;
    protected double altura;

    public Triangulo(String figura, double base, double altura) {
        figura1 = figura;
        this.base = base;
        this.altura = altura;
        calcularArea();
    }

    @Override
    public void calcularArea() {
        area = (base*altura/2);
        figura = figura1;
    }

}

