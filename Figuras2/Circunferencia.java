public abstract class Circunferencia extends FigurasGeometricas{
    protected double radio;
    public Circunferencia(String figura, double radio) {
        this.radio = radio;
        calcularArea();
        calcularPerimetro();
        setFigura(figura);
    }
    @Override
    public void calcularArea() {
        area = Math.PI * Math.pow(radio, 2);
    }
    @Override
    public void calcularPerimetro() {
        perimetro = 2 * Math.PI * radio;
    }



}
