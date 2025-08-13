public abstract class ElementoRestaurante
{
    protected String nombre;
    protected double precio;

    public ElementoRestaurante(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public abstract void calcularTotal();
}
