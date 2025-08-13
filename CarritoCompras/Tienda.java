public abstract class Tienda {
    protected double precioTotal;

    public Tienda(double precioTotal) {
        this.precioTotal = precioTotal;
    }

    public abstract void calcularTotal();
}
