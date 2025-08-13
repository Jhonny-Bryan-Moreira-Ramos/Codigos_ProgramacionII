public abstract class FigurasGeometricas {
    protected String figura;
    protected double perimetro;
    protected double area;

    protected abstract void calcularArea();
    protected abstract void calcularPerimetro();

    public void setFigura(String figura) {
        this.figura = figura;
    }
}
