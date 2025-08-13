public abstract class Cuadrilátero extends FigurasGeometricas {
    protected double ladoA;
    protected double ladoB;

    public Cuadrilátero(String figura, double ladoA, double ladoB) {
        this.ladoA = ladoA;
        this.ladoB = ladoB;
        calcularArea();
        calcularPerimetro();
        setFigura(figura);
    }

    @Override
    public void calcularArea() {
        area = ladoA * ladoB;
    }

    @Override
    public void calcularPerimetro() {
        perimetro = 2 * (ladoA + ladoB) ;
    }

}
